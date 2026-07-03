package com.backend.controller;

import com.backend.entity.Patient;
import com.backend.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "*")
@Tag(name = "患者管理", description = "患者信息相关接口")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @GetMapping
    @Operation(summary = "获取所有患者", description = "获取系统中所有患者的信息列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取患者列表")
    })
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取患者", description = "通过患者ID获取患者详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取患者信息"),
            @ApiResponse(responseCode = "404", description = "患者不存在")
    })
    public ResponseEntity<Patient> getPatient(
            @PathVariable
            @Parameter(description = "患者ID")
            Long id) {
        return patientService.getPatientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{patientCode}")
    @Operation(summary = "根据患者编码获取患者", description = "通过患者编码获取患者详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取患者信息"),
            @ApiResponse(responseCode = "404", description = "患者不存在")
    })
    public ResponseEntity<Patient> getPatientByCode(
            @PathVariable
            @Parameter(description = "患者编码")
            String patientCode) {
        return patientService.getPatientByCode(patientCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "创建患者", description = "创建新的患者记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建患者"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<Patient> createPatient(
            @RequestBody
            @Parameter(description = "患者信息")
            Patient patient) {
        Patient created = patientService.createPatient(patient);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新患者", description = "更新患者的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新患者"),
            @ApiResponse(responseCode = "404", description = "患者不存在")
    })
    public ResponseEntity<Patient> updatePatient(
            @PathVariable
            @Parameter(description = "患者ID")
            Long id,
            @RequestBody
            @Parameter(description = "患者信息")
            Patient patient) {
        Patient updated = patientService.updatePatient(id, patient);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除患者", description = "删除指定患者的记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除患者"),
            @ApiResponse(responseCode = "404", description = "患者不存在")
    })
    public ResponseEntity<Void> deletePatient(
            @PathVariable
            @Parameter(description = "患者ID")
            Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "搜索患者", description = "根据关键词搜索患者信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功查询患者列表")
    })
    public ResponseEntity<List<Patient>> searchPatients(
            @RequestParam
            @Parameter(description = "搜索关键词")
            String keyword) {
        return ResponseEntity.ok(patientService.searchPatients(keyword));
    }
}
