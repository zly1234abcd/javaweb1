package com.backend.controller;

import com.backend.entity.MedicalRecord;
import com.backend.service.MedicalRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/medical-records")
@CrossOrigin(origins = "*")
@Tag(name = "病历管理", description = "患者病历相关接口")
public class MedicalRecordController {
    @Autowired
    private MedicalRecordService medicalRecordService;

    @GetMapping
    @Operation(summary = "获取所有病历", description = "获取系统中所有的病历记录列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取病历列表")
    })
    public ResponseEntity<List<MedicalRecord>> getAllRecords() {
        return ResponseEntity.ok(medicalRecordService.getAllRecords());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取病历", description = "通过病历ID获取病历详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取病历信息"),
            @ApiResponse(responseCode = "404", description = "病历不存在")
    })
    public ResponseEntity<MedicalRecord> getRecord(
            @PathVariable
            @Parameter(description = "病历ID")
            Long id) {
        return medicalRecordService.getRecordById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "获取患者病历", description = "根据患者ID获取该患者的所有病历记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取患者病历列表")
    })
    public ResponseEntity<List<MedicalRecord>> getRecordsByPatient(
            @PathVariable
            @Parameter(description = "患者ID")
            Long patientId) {
        return ResponseEntity.ok(medicalRecordService.getRecordsByPatient(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "获取医生病历", description = "根据医生ID获取该医生创建的所有病历")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取病历列表")
    })
    public ResponseEntity<List<MedicalRecord>> getRecordsByDoctor(
            @PathVariable
            @Parameter(description = "医生ID")
            Long doctorId) {
        return ResponseEntity.ok(medicalRecordService.getRecordsByDoctor(doctorId));
    }

    @PostMapping
    @Operation(summary = "创建病历", description = "创建新的病历记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建病历"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<MedicalRecord> createRecord(
            @RequestBody
            @Parameter(description = "病历信息")
            MedicalRecord record) {
        return ResponseEntity.ok(medicalRecordService.createRecord(record));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新病历", description = "更新病历的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新病历"),
            @ApiResponse(responseCode = "404", description = "病历不存在")
    })
    public ResponseEntity<MedicalRecord> updateRecord(
            @PathVariable
            @Parameter(description = "病历ID")
            Long id,
            @RequestBody
            @Parameter(description = "病历信息")
            MedicalRecord record) {
        return ResponseEntity.ok(medicalRecordService.updateRecord(id, record));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除病历", description = "删除指定的病历记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除病历"),
            @ApiResponse(responseCode = "404", description = "病历不存在")
    })
    public ResponseEntity<Void> deleteRecord(
            @PathVariable
            @Parameter(description = "病历ID")
            Long id) {
        medicalRecordService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }
}
