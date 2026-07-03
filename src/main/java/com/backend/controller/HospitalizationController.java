package com.backend.controller;

import com.backend.entity.Hospitalization;
import com.backend.service.HospitalizationService;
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
@RequestMapping("/hospitalizations")
@CrossOrigin(origins = "*")
@Tag(name = "住院管理", description = "患者住院相关接口")
public class HospitalizationController {
    @Autowired
    private HospitalizationService hospitalizationService;

    @GetMapping
    @Operation(summary = "获取所有住院", description = "获取系统中所有的住院记录列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取住院列表")
    })
    public ResponseEntity<List<Hospitalization>> getAllHospitalizations() {
        return ResponseEntity.ok(hospitalizationService.getAllHospitalizations());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取住院", description = "通过住院ID获取住院详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取住院信息"),
            @ApiResponse(responseCode = "404", description = "住院记录不存在")
    })
    public ResponseEntity<Hospitalization> getHospitalization(
            @PathVariable
            @Parameter(description = "住院ID")
            Long id) {
        return hospitalizationService.getHospitalizationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "获取患者住院", description = "根据患者ID获取该患者的所有住院记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取住院列表")
    })
    public ResponseEntity<List<Hospitalization>> getHospitalizationsByPatient(
            @PathVariable
            @Parameter(description = "患者ID")
            Long patientId) {
        return ResponseEntity.ok(hospitalizationService.getHospitalizationsByPatient(patientId));
    }

    @PostMapping
    @Operation(summary = "创建住院", description = "创建新的住院记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建住院"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<Hospitalization> createHospitalization(
            @RequestBody
            @Parameter(description = "住院信息")
            Hospitalization hospitalization) {
        return ResponseEntity.ok(hospitalizationService.createHospitalization(hospitalization));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新住院", description = "更新住院的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新住院"),
            @ApiResponse(responseCode = "404", description = "住院记录不存在")
    })
    public ResponseEntity<Hospitalization> updateHospitalization(
            @PathVariable
            @Parameter(description = "住院ID")
            Long id,
            @RequestBody
            @Parameter(description = "住院信息")
            Hospitalization hospitalization) {
        return ResponseEntity.ok(hospitalizationService.updateHospitalization(id, hospitalization));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除住院", description = "删除指定的住院记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除住院"),
            @ApiResponse(responseCode = "404", description = "住院记录不存在")
    })
    public ResponseEntity<Void> deleteHospitalization(
            @PathVariable
            @Parameter(description = "住院ID")
            Long id) {
        hospitalizationService.deleteHospitalization(id);
        return ResponseEntity.noContent().build();
    }
}
