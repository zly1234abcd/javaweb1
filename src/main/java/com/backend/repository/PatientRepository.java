package com.backend.repository;

import com.backend.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByPatientCode(String patientCode);
    List<Patient> findByFirstNameContainingOrLastNameContaining(String firstName, String lastName);

    @Query("SELECT p FROM Patient p WHERE p.isActive = true ORDER BY p.createdAt DESC")
    List<Patient> findAllActive();

    @Query("SELECT p FROM Patient p WHERE p.isActive = true AND (p.firstName LIKE %:keyword% OR p.lastName LIKE %:keyword%)")
    List<Patient> searchByName(@Param("keyword") String keyword);
}
