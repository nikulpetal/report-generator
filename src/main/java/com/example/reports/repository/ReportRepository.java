package com.example.reports.repository;

import com.example.reports.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByUserId(Long userId);
    List<Report> findByStatus(String status);
    long countByStatus(String status);
    long countByFileFormat(String fileFormat);
}