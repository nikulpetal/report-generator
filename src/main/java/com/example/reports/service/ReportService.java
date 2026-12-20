package com.example.reports.service;

import com.example.reports.entity.Report;
import com.example.reports.entity.ReportLog;
import com.example.reports.entity.ReportTemplate;
import com.example.reports.entity.User;
import com.example.reports.repository.ReportLogRepository;
import com.example.reports.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reportRepository;
    private final ReportLogRepository logRepository;

    public ReportService(ReportRepository reportRepository,
                         ReportLogRepository logRepository) {
        this.reportRepository = reportRepository;
        this.logRepository = logRepository;
    }

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public Report getReportById(Long id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found: " + id));
    }

    public Report createReport(String name, String description, String format,
                               ReportTemplate template, User user) {
        Report report = new Report();
        report.setName(name);
        report.setDescription(description);
        report.setFileFormat(format);
        report.setTemplate(template);
        report.setUser(user);
        report.setStatus("GENERATING");
        report.setCreatedAt(LocalDateTime.now());
        return reportRepository.save(report);
    }

    public Report markCompleted(Report report, String filePath, long fileSize) {
        report.setFilePath(filePath);
        report.setFileSize(fileSize);
        report.setStatus("COMPLETED");
        report.setGeneratedAt(LocalDateTime.now());
        Report saved = reportRepository.save(report);
        addLog(saved, "GENERATED", "Report generated successfully");
        return saved;
    }

    public Report markFailed(Report report, String reason) {
        report.setStatus("FAILED");
        Report saved = reportRepository.save(report);
        addLog(saved, "FAILED", reason);
        return saved;
    }

    public void addLog(Report report, String action, String message) {
        ReportLog log = new ReportLog();
        log.setReport(report);
        log.setUser(report.getUser());
        log.setAction(action);
        log.setMessage(message);
        log.setCreatedAt(LocalDateTime.now());
        logRepository.save(log);
    }

    public void deleteReport(Long id) {
        reportRepository.findById(id).ifPresent(reportRepository::delete);
    }
}