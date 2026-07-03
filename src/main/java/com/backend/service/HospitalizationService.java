package com.backend.service;

import com.backend.entity.Hospitalization;
import com.backend.repository.HospitalizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HospitalizationService {
    @Autowired
    private HospitalizationRepository hospitalizationRepository;

    @Cacheable(value = "hospitalizations", key = "'all'")
    public List<Hospitalization> getAllHospitalizations() {
        return hospitalizationRepository.findAll();
    }

    @Cacheable(value = "hospitalization", key = "#id")
    public Optional<Hospitalization> getHospitalizationById(Long id) {
        return hospitalizationRepository.findById(id);
    }

    @Cacheable(value = "hospitalizations", key = "#patientId")
    public List<Hospitalization> getHospitalizationsByPatient(Long patientId) {
        return hospitalizationRepository.findByPatientId(patientId);
    }

    @CacheEvict(value = {"hospitalizations", "hospitalization"}, allEntries = true)
    public Hospitalization createHospitalization(Hospitalization hospitalization) {
        return hospitalizationRepository.save(hospitalization);
    }

    @CacheEvict(value = {"hospitalizations", "hospitalization"}, allEntries = true)
    public Hospitalization updateHospitalization(Long id, Hospitalization details) {
        return hospitalizationRepository.findById(id).map(hosp -> {
            hosp.setStatus(details.getStatus());
            hosp.setDischargeDate(details.getDischargeDate());
            hosp.setDiagnosis(details.getDiagnosis());
            return hospitalizationRepository.save(hosp);
        }).orElseThrow(() -> new RuntimeException("住院记录不存在"));
    }

    @CacheEvict(value = {"hospitalizations", "hospitalization"}, allEntries = true)
    public void deleteHospitalization(Long id) {
        hospitalizationRepository.deleteById(id);
    }

    public List<Hospitalization> getHospitalizationsByStatus(String status) {
        return hospitalizationRepository.findByStatus(status);
    }
}
