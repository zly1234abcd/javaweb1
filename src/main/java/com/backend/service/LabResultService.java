package com.backend.service;

import com.backend.entity.LabResult;
import com.backend.repository.LabResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LabResultService {
    @Autowired
    private LabResultRepository labResultRepository;

    @Cacheable(value = "labResults", key = "'all'")
    public List<LabResult> getAllLabResults() {
        return labResultRepository.findAll();
    }

    @Cacheable(value = "labResult", key = "#id")
    public Optional<LabResult> getLabResultById(Long id) {
        return labResultRepository.findById(id);
    }

    @Cacheable(value = "labResults", key = "#patientId")
    public List<LabResult> getLabResultsByPatient(Long patientId) {
        return labResultRepository.findByPatientId(patientId);
    }

    @CacheEvict(value = {"labResults", "labResult"}, allEntries = true)
    public LabResult createLabResult(LabResult labResult) {
        return labResultRepository.save(labResult);
    }

    @CacheEvict(value = {"labResults", "labResult"}, allEntries = true)
    public LabResult updateLabResult(Long id, LabResult details) {
        return labResultRepository.findById(id).map(result -> {
            result.setResult(details.getResult());
            result.setStatus(details.getStatus());
            return labResultRepository.save(result);
        }).orElseThrow(() -> new RuntimeException("检验结果不存在"));
    }

    @CacheEvict(value = {"labResults", "labResult"}, allEntries = true)
    public void deleteLabResult(Long id) {
        labResultRepository.deleteById(id);
    }

    public List<LabResult> getLabResultsByStatus(String status) {
        return labResultRepository.findByStatus(status);
    }
}
