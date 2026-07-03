package com.backend.repository;

import com.backend.entity.Hospitalization;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface HospitalizationRepository extends JpaRepository<Hospitalization, Long> {
    List<Hospitalization> findByPatientId(Long patientId);
    List<Hospitalization> findByStatus(String status);
    List<Hospitalization> findByAdmissionDateBetween(LocalDate start, LocalDate end);
}
