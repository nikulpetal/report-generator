package com.example.reports.repository;

import com.example.reports.entity.ReportLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReportLogRepository extends JpaRepository<ReportLog, Long> {
    List<ReportLog> findByReportId(Long reportId);
    List<ReportLog> findTop20ByOrderByCreatedAtDesc();
}