package com.backend.repository;

import com.backend.entity.LabResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface LabResultRepository extends JpaRepository<LabResult, Long> {
    List<LabResult> findByPatientId(Long patientId);
    List<LabResult> findByStatus(String status);
    List<LabResult> findByTestDateBetween(LocalDateTime start, LocalDateTime end);
}
