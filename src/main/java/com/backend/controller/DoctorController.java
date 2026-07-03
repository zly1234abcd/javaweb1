package com.backend.controller;

import com.backend.entity.Doctor;
import com.backend.service.DoctorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doctors")
@CrossOrigin(origins = "*")
@Tag(name = "医生管理", description = "医生信息相关接口")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping
    @Operation(summary = "获取所有医生", description = "获取系统中所有医生的信息列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取医生列表")
    })
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取医生", description = "通过医生ID获取医生详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取医生信息"),
            @ApiResponse(responseCode = "404", description = "医生不存在")
    })
    public ResponseEntity<Doctor> getDoctor(
            @PathVariable
            @Parameter(description = "医生ID")
            Long id) {
        return doctorService.getDoctorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "获取科室医生", description = "根据科室ID获取该科室的所有医生")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取医生列表")
    })
    public ResponseEntity<List<Doctor>> getDoctorsByDepartment(
            @PathVariable
            @Parameter(description = "科室ID")
            Long departmentId) {
        return ResponseEntity.ok(doctorService.getDoctorsByDepartment(departmentId));
    }

    @GetMapping("/specialization/{specialization}")
    @Operation(summary = "获取专科医生", description = "根据专科获取具有该专科的所有医生")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取医生列表")
    })
    public ResponseEntity<List<Doctor>> getDoctorsBySpecialization(
            @PathVariable
            @Parameter(description = "专科")
            String specialization) {
        return ResponseEntity.ok(doctorService.getDoctorsBySpecialization(specialization));
    }

    @PostMapping
    @Operation(summary = "创建医生", description = "创建新的医生记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建医生"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<Doctor> createDoctor(
            @RequestBody
            @Parameter(description = "医生信息")
            Doctor doctor) {
        return ResponseEntity.ok(doctorService.createDoctor(doctor));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新医生", description = "更新医生的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新医生"),
            @ApiResponse(responseCode = "404", description = "医生不存在")
    })
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable
            @Parameter(description = "医生ID")
            Long id,
            @RequestBody
            @Parameter(description = "医生信息")
            Doctor doctor) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, doctor));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除医生", description = "删除指定的医生记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除医生"),
            @ApiResponse(responseCode = "404", description = "医生不存在")
    })
    public ResponseEntity<Void> deleteDoctor(
            @PathVariable
            @Parameter(description = "医生ID")
            Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
