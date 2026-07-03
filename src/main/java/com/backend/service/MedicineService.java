package com.backend.service;

import com.backend.entity.Medicine;
import com.backend.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MedicineService {
    @Autowired
    private MedicineRepository medicineRepository;

    @Cacheable(value = "medicines", key = "'all'")
    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    @Cacheable(value = "medicine", key = "#id")
    public Optional<Medicine> getMedicineById(Long id) {
        return medicineRepository.findById(id);
    }

    @Cacheable(value = "medicine", key = "#name")
    public Optional<Medicine> getMedicineByName(String name) {
        return medicineRepository.findByMedicineName(name);
    }

    @CacheEvict(value = {"medicines", "medicine"}, allEntries = true)
    public Medicine createMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    @CacheEvict(value = {"medicines", "medicine"}, allEntries = true)
    public Medicine updateMedicine(Long id, Medicine details) {
        return medicineRepository.findById(id).map(medicine -> {
            medicine.setMedicineName(details.getMedicineName());
            medicine.setSpecification(details.getSpecification());
            medicine.setPrice(details.getPrice());
            medicine.setStock(details.getStock());
            return medicineRepository.save(medicine);
        }).orElseThrow(() -> new RuntimeException("药物不存在"));
    }

    @CacheEvict(value = {"medicines", "medicine"}, allEntries = true)
    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }

    public List<Medicine> getMedicinesByManufacturer(String manufacturer) {
        return medicineRepository.findByManufacturer(manufacturer);
    }

    public List<Medicine> getMedicinesInStock() {
        return medicineRepository.findByStockGreaterThan(0);
    }
}
