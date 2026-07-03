package com.backend.repository;

import com.backend.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByDoctorCode(String doctorCode);
    List<Doctor> findByDepartmentId(Long departmentId);
    List<Doctor> findByIsActiveTrue();
    List<Doctor> findBySpecialization(String specialization);
}
