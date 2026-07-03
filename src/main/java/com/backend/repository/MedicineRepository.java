package com.backend.repository;

import com.backend.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    Optional<Medicine> findByMedicineName(String medicineName);
    List<Medicine> findByManufacturer(String manufacturer);
    List<Medicine> findByStockGreaterThan(Integer stock);
}
