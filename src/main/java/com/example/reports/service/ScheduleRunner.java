package com.example.reports.service;

import com.example.reports.entity.Report;
import com.example.reports.entity.ReportSchedule;
import com.example.reports.repository.ReportScheduleRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDateTime;

@Service
public class ScheduleRunner {

    private final ReportScheduleRepository scheduleRepository;
    private final EmailService emailService;
    private final ReportService reportService;

    public ScheduleRunner(ReportScheduleRepository scheduleRepository,
                          EmailService emailService,
                          ReportService reportService) {
        this.scheduleRepository = scheduleRepository;
        this.emailService = emailService;
        this.reportService = reportService;
    }

    // Har 1 minute mein check karta hai
    @Scheduled(fixedRate = 60000)
    public void run() {
        LocalDateTime now = LocalDateTime.now();
        for (ReportSchedule s : scheduleRepository.findByIsActiveTrue()) {
            if (s.getNextRunAt() == null || s.getNextRunAt().isAfter(now)) continue;
            try {
                Report r = s.getReport();
                if (Boolean.TRUE.equals(s.getSendEmail()) && r != null && r.getFilePath() != null) {
                    emailService.sendReport(s.getRecipients(), s.getEmailSubject(),
                            s.getEmailBody() == null ? "Scheduled report" : s.getEmailBody(),
                            new File(r.getFilePath()));
                    reportService.addLog(r, "SENT", "Scheduled email to " + s.getRecipients());
                }
            } catch (Exception e) {
                if (s.getReport() != null) reportService.addLog(s.getReport(), "FAILED", "Schedule failed: " + e.getMessage());
            }
            s.setLastRunAt(now);
            s.setNextRunAt(next(s, now));
            scheduleRepository.save(s);
        }
    }

    private LocalDateTime next(ReportSchedule s, LocalDateTime from) {
        return switch (s.getFrequency() == null ? "DAILY" : s.getFrequency()) {
            case "WEEKLY" -> from.plusWeeks(1);
            case "MONTHLY" -> from.plusMonths(1);
            default -> from.plusDays(1);
        };
    }
}