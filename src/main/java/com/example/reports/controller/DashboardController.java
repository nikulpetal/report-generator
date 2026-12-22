package com.example.reports.controller;

import com.example.reports.repository.ReportRepository;
import com.example.reports.repository.ReportScheduleRepository;
import com.example.reports.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final ReportRepository reportRepository;
    private final ReportScheduleRepository scheduleRepository;
    private final UserRepository userRepository;

    public DashboardController(ReportRepository reportRepository,
                               ReportScheduleRepository scheduleRepository,
                               UserRepository userRepository) {
        this.reportRepository = reportRepository;
        this.scheduleRepository = scheduleRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalReports", reportRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("totalSchedules", scheduleRepository.count());
        model.addAttribute("completed", reportRepository.countByStatus("COMPLETED"));
        model.addAttribute("failed", reportRepository.countByStatus("FAILED"));
        model.addAttribute("excel", reportRepository.countByFileFormat("EXCEL"));
        model.addAttribute("csv", reportRepository.countByFileFormat("CSV"));
        model.addAttribute("pdf", reportRepository.countByFileFormat("PDF"));
        return "dashboard";
    }
}