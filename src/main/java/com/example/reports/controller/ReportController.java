package com.example.reports.controller;

import com.example.reports.entity.Report;
import com.example.reports.entity.User;
import com.example.reports.repository.ReportRepository;
import com.example.reports.repository.UserRepository;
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

    public ReportController(ReportRepository reportRepository,
                            UserRepository userRepository,
                            ReportService reportService,
                            ExportService exportService) {
        this.reportRepository = reportRepository;
        this.userRepository = userRepository;
        this.reportService = reportService;
        this.exportService = exportService;
    }

    // Reports ki list + naya report banane ka form
    @GetMapping("/reports")
    public String reportsPage(Model model) {
        model.addAttribute("reports", reportRepository.findAll());
        return "reports";
    }

    // Report generate karna (abhi users table ka data)
    @PostMapping("/reports/generate")
    public String generate(@RequestParam String name,
                           @RequestParam String format,
                           Authentication authentication) {

        User currentUser = userRepository.findByUsername(authentication.getName()).orElseThrow();
        Report report = reportService.createReport(name, "Users report", format, null, currentUser);

        try {
            List<String> headers = List.of("ID", "Username", "Email", "First Name", "Last Name", "Role");
            List<List<String>> rows = new ArrayList<>();
            for (User u : userRepository.findAll()) {
                rows.add(List.of(
                        String.valueOf(u.getId()),
                        nvl(u.getUsername()),
                        nvl(u.getEmail()),
                        nvl(u.getFirstName()),
                        nvl(u.getLastName()),
                        nvl(u.getRole())
                ));
            }

            String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fileName = name.replaceAll("[^a-zA-Z0-9]", "_") + "_" + stamp;

            File file;
            if ("CSV".equalsIgnoreCase(format)) {
                file = exportService.exportToCsv(fileName, headers, rows);
            } else if ("PDF".equalsIgnoreCase(format)) {
                file = exportService.exportToPdf(fileName, name, headers, rows);
            } else {
                file = exportService.exportToExcel(fileName, headers, rows);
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

    private String nvl(String s) {
        return s == null ? "" : s;
    }
}