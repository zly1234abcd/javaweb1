package com.backend.service;

import com.backend.entity.Patient;
import com.backend.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    @Cacheable(value = "patients", key = "'all'")
    public List<Patient> getAllPatients() {
        return patientRepository.findAllActive();
    }

    @Cacheable(value = "patient", key = "#id")
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    @Cacheable(value = "patient", key = "#patientCode")
    public Optional<Patient> getPatientByCode(String patientCode) {
        return patientRepository.findByPatientCode(patientCode);
    }

    @CacheEvict(value = {"patients", "patient"}, allEntries = true)
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @CacheEvict(value = {"patients", "patient"}, allEntries = true)
    public Patient updatePatient(Long id, Patient patientDetails) {
        return patientRepository.findById(id).map(patient -> {
            patient.setFirstName(patientDetails.getFirstName());
            patient.setLastName(patientDetails.getLastName());
            patient.setDateOfBirth(patientDetails.getDateOfBirth());
            patient.setGender(patientDetails.getGender());
            patient.setPhone(patientDetails.getPhone());
            patient.setEmail(patientDetails.getEmail());
            patient.setIdCard(patientDetails.getIdCard());
            patient.setAddress(patientDetails.getAddress());
            patient.setEmergencyContact(patientDetails.getEmergencyContact());
            patient.setMedicalHistory(patientDetails.getMedicalHistory());
            patient.setAllergies(patientDetails.getAllergies());
            patient.setInsuranceNumber(patientDetails.getInsuranceNumber());
            return patientRepository.save(patient);
        }).orElseThrow(() -> new RuntimeException("患者不存在"));
    }

    @CacheEvict(value = {"patients", "patient"}, allEntries = true)
    public void deletePatient(Long id) {
        patientRepository.findById(id).ifPresent(patient -> {
            patient.setIsActive(false);
            patientRepository.save(patient);
        });
    }

    public List<Patient> searchPatients(String keyword) {
        return patientRepository.searchByName(keyword);
    }
}
