package com.backend.service;

import com.backend.entity.Doctor;
import com.backend.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    @Cacheable(value = "doctors", key = "'all'")
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findByIsActiveTrue();
    }

    @Cacheable(value = "doctor", key = "#id")
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    @Cacheable(value = "doctors", key = "#departmentId")
    public List<Doctor> getDoctorsByDepartment(Long departmentId) {
        return doctorRepository.findByDepartmentId(departmentId);
    }

    @Cacheable(value = "doctors", key = "#specialization")
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }

    @CacheEvict(value = {"doctors", "doctor"}, allEntries = true)
    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @CacheEvict(value = {"doctors", "doctor"}, allEntries = true)
    public Doctor updateDoctor(Long id, Doctor details) {
        return doctorRepository.findById(id).map(doctor -> {
            doctor.setFirstName(details.getFirstName());
            doctor.setLastName(details.getLastName());
            doctor.setSpecialization(details.getSpecialization());
            doctor.setDepartmentId(details.getDepartmentId());
            doctor.setPhone(details.getPhone());
            doctor.setEmail(details.getEmail());
            return doctorRepository.save(doctor);
        }).orElseThrow(() -> new RuntimeException("医生不存在"));
    }

    @CacheEvict(value = {"doctors", "doctor"}, allEntries = true)
    public void deleteDoctor(Long id) {
        doctorRepository.findById(id).ifPresent(doctor -> {
            doctor.setIsActive(false);
            doctorRepository.save(doctor);
        });
    }
}
