package com.example.reports.repository;

import com.example.reports.entity.DataSource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DataSourceRepository extends JpaRepository<DataSource, Long> {
    List<DataSource> findByIsActiveTrue();
}