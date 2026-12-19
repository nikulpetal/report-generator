package com.example.reports.service;

import com.example.reports.entity.ReportTemplate;
import com.example.reports.repository.ReportTemplateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportTemplateService {

    private final ReportTemplateRepository templateRepository;

    public ReportTemplateService(ReportTemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
    }

    public List<ReportTemplate> getAllTemplates() {
        return templateRepository.findAll();
    }

    public ReportTemplate getTemplateById(Long id) {
        return templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found: " + id));
    }

    public ReportTemplate saveTemplate(ReportTemplate template) {
        if (template.getId() == null) {
            template.setCreatedAt(LocalDateTime.now());
        }
        template.setUpdatedAt(LocalDateTime.now());
        return templateRepository.save(template);
    }

    public void deleteTemplate(Long id) {
        templateRepository.deleteById(id);
    }
}