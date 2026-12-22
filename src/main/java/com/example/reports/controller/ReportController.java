package com.example.reports.controller;

import com.example.reports.entity.Report;
import com.example.reports.entity.ReportSchedule;
import com.example.reports.entity.User;
import com.example.reports.repository.ReportRepository;
import com.example.reports.repository.ReportScheduleRepository;
import com.example.reports.repository.UserRepository;
import com.example.reports.service.EmailService;
import com.example.reports.service.ExportService;
import com.example.reports.service.ReportService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ReportController {

    private final ReportRepository reportRepository;
    private final UserRepository userRepository;
    private final ReportService reportService;
    private final ExportService exportService;
    private final EmailService emailService;
    private final ReportScheduleRepository scheduleRepository;

    public ReportController(ReportRepository reportRepository,
                            UserRepository userRepository,
                            ReportService reportService,
                            ExportService exportService,
                            EmailService emailService,
                            ReportScheduleRepository scheduleRepository) {
        this.reportRepository = reportRepository;
        this.userRepository = userRepository;
        this.reportService = reportService;
        this.exportService = exportService;
        this.emailService = emailService;
        this.scheduleRepository = scheduleRepository;
    }

    // Reports ki list + naya report banane ka form
    @GetMapping("/reports")
    public String reportsPage(Model model) {
        model.addAttribute("reports", reportRepository.findAll());
        return "reports";
    }

    // Report generate karna
    @PostMapping("/reports/generate")
    public String generate(@RequestParam String name,
                           @RequestParam String format,
                           @RequestParam(required = false) List<String> columns,
                           @RequestParam(required = false) String role,
                           Authentication authentication) {

        User currentUser = userRepository.findByUsername(authentication.getName()).orElseThrow();
        Report report = reportService.createReport(name, "Users report", format, null, currentUser);

        try {
            if (columns == null || columns.isEmpty()) {
                columns = List.of("ID", "Username", "Email", "First Name", "Last Name", "Role");
            }

            List<User> users = userRepository.findAll();
            if (role != null && !role.isBlank()) {
                users = users.stream()
                        .filter(u -> role.equalsIgnoreCase(u.getRole()))
                        .toList();
            }

            List<List<String>> rows = new ArrayList<>();
            for (User u : users) {
                List<String> row = new ArrayList<>();
                for (String c : columns) {
                    switch (c) {
                        case "ID" -> row.add(String.valueOf(u.getId()));
                        case "Username" -> row.add(nvl(u.getUsername()));
                        case "Email" -> row.add(nvl(u.getEmail()));
                        case "First Name" -> row.add(nvl(u.getFirstName()));
                        case "Last Name" -> row.add(nvl(u.getLastName()));
                        case "Role" -> row.add(nvl(u.getRole()));
                        default -> row.add("");
                    }
                }
                rows.add(row);
            }

            String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fileName = name.replaceAll("[^a-zA-Z0-9]", "_") + "_" + stamp;

            File file;
            if ("CSV".equalsIgnoreCase(format)) {
                file = exportService.exportToCsv(fileName, columns, rows);
            } else if ("PDF".equalsIgnoreCase(format)) {
                file = exportService.exportToPdf(fileName, name, columns, rows);
            } else {
                file = exportService.exportToExcel(fileName, columns, rows);
            }

            reportService.markCompleted(report, file.getPath(), file.length());
        } catch (Exception e) {
            reportService.markFailed(report, e.getMessage());
        }

        return "redirect:/reports";
    }

    // File download
    @GetMapping("/reports/download/{id}")
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        Report report = reportService.getReportById(id);
        File file = new File(report.getFilePath());
        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
                .body(resource);
    }

    // Report delete
    @PostMapping("/reports/delete/{id}")
    public String delete(@PathVariable Long id) {
        reportService.deleteReport(id);
        return "redirect:/reports";
    }

    // Report email karna
    @PostMapping("/reports/email/{id}")
    public String emailReport(@PathVariable Long id,
                              @RequestParam String to,
                              RedirectAttributes ra) {
        Report report = reportService.getReportById(id);
        try {
            emailService.sendReport(to, "Report: " + report.getName(),
                    "Please find the attached report.", new File(report.getFilePath()));
            reportService.addLog(report, "SENT", "Emailed to " + to);
            ra.addFlashAttribute("msg", "Email sent to " + to);
        } catch (Exception e) {
            reportService.addLog(report, "FAILED", "Email failed: " + e.getMessage());
            ra.addFlashAttribute("msg", "Email failed: " + e.getMessage());
        }
        return "redirect:/reports";
    }

    // Report schedule karna
    @PostMapping("/reports/schedule/{id}")
    public String schedule(@PathVariable Long id,
                           @RequestParam String frequency,
                           @RequestParam String recipients,
                           Authentication authentication,
                           RedirectAttributes ra) {
        Report report = reportService.getReportById(id);
        ReportSchedule s = new ReportSchedule();
        s.setReport(report);
        s.setUser(userRepository.findByUsername(authentication.getName()).orElseThrow());
        s.setFrequency(frequency);
        s.setRecipients(recipients);
        s.setEmailSubject("Scheduled: " + report.getName());
        s.setIsActive(true);
        s.setSendEmail(true);
        s.setCreatedAt(LocalDateTime.now());
        s.setNextRunAt(LocalDateTime.now().plusMinutes(1));
        scheduleRepository.save(s);
        ra.addFlashAttribute("msg", "Scheduled " + frequency + " to " + recipients);
        return "redirect:/reports";
    }

    private String nvl(String s) {
        return s == null ? "" : s;
    }
}