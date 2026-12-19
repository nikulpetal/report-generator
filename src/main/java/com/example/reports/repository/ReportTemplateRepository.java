package com.example.reports.repository;

import com.example.reports.entity.ReportTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReportTemplateRepository extends JpaRepository<ReportTemplate, Long> {
    List<ReportTemplate> findByIsActiveTrue();
}