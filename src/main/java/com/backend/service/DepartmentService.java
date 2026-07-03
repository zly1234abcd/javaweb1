package com.backend.service;

import com.backend.entity.Department;
import com.backend.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Cacheable(value = "departments", key = "'all'")
    public List<Department> getAllDepartments() {
        return departmentRepository.findByIsActiveTrue();
    }

    @Cacheable(value = "department", key = "#id")
    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    @CacheEvict(value = {"departments", "department"}, allEntries = true)
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @CacheEvict(value = {"departments", "department"}, allEntries = true)
    public Department updateDepartment(Long id, Department details) {
        return departmentRepository.findById(id).map(dept -> {
            dept.setDeptName(details.getDeptName());
            dept.setDescription(details.getDescription());
            dept.setLocation(details.getLocation());
            return departmentRepository.save(dept);
        }).orElseThrow(() -> new RuntimeException("科室不存在"));
    }

    @CacheEvict(value = {"departments", "department"}, allEntries = true)
    public void deleteDepartment(Long id) {
        departmentRepository.findById(id).ifPresent(dept -> {
            dept.setIsActive(false);
            departmentRepository.save(dept);
        });
    }
}
