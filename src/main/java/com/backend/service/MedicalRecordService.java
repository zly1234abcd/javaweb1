package com.backend.service;

import com.backend.entity.MedicalRecord;
import com.backend.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordService {
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Cacheable(value = "records", key = "'all'")
    public List<MedicalRecord> getAllRecords() {
        return medicalRecordRepository.findAll();
    }

    @Cacheable(value = "record", key = "#id")
    public Optional<MedicalRecord> getRecordById(Long id) {
        return medicalRecordRepository.findById(id);
    }

    @Cacheable(value = "records", key = "#patientId")
    public List<MedicalRecord> getRecordsByPatient(Long patientId) {
        return medicalRecordRepository.findByPatientId(patientId);
    }

    @Cacheable(value = "records", key = "#doctorId")
    public List<MedicalRecord> getRecordsByDoctor(Long doctorId) {
        return medicalRecordRepository.findByDoctorId(doctorId);
    }

    @CacheEvict(value = {"records", "record"}, allEntries = true)
    public MedicalRecord createRecord(MedicalRecord record) {
        return medicalRecordRepository.save(record);
    }

    @CacheEvict(value = {"records", "record"}, allEntries = true)
    public MedicalRecord updateRecord(Long id, MedicalRecord details) {
        return medicalRecordRepository.findById(id).map(record -> {
            record.setDiagnosis(details.getDiagnosis());
            record.setTreatment(details.getTreatment());
            record.setPrescription(details.getPrescription());
            return medicalRecordRepository.save(record);
        }).orElseThrow(() -> new RuntimeException("医疗记录不存在"));
    }

    @CacheEvict(value = {"records", "record"}, allEntries = true)
    public void deleteRecord(Long id) {
        medicalRecordRepository.deleteById(id);
    }

    public List<MedicalRecord> getRecordsByDateRange(LocalDateTime start, LocalDateTime end) {
        return medicalRecordRepository.findByVisitDateBetween(start, end);
    }
}
