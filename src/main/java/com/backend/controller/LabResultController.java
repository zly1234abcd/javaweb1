package com.backend.controller;

import com.backend.entity.LabResult;
import com.backend.service.LabResultService;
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
@RequestMapping("/lab-results")
@CrossOrigin(origins = "*")
@Tag(name = "检验结果管理", description = "患者检验结果相关接口")
public class LabResultController {
    @Autowired
    private LabResultService labResultService;

    @GetMapping
    @Operation(summary = "获取所有检验结果", description = "获取系统中所有的检验结果列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取检验结果列表")
    })
    public ResponseEntity<List<LabResult>> getAllLabResults() {
        return ResponseEntity.ok(labResultService.getAllLabResults());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取检验结果", description = "通过检验结果ID获取检验结果详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取检验结果"),
            @ApiResponse(responseCode = "404", description = "检验结果不存在")
    })
    public ResponseEntity<LabResult> getLabResult(
            @PathVariable
            @Parameter(description = "检验结果ID")
            Long id) {
        return labResultService.getLabResultById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "获取患者检验结果", description = "根据患者ID获取该患者的所有检验结果")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取检验结果列表")
    })
    public ResponseEntity<List<LabResult>> getLabResultsByPatient(
            @PathVariable
            @Parameter(description = "患者ID")
            Long patientId) {
        return ResponseEntity.ok(labResultService.getLabResultsByPatient(patientId));
    }

    @PostMapping
    @Operation(summary = "创建检验结果", description = "创建新的检验结果记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建检验结果"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<LabResult> createLabResult(
            @RequestBody
            @Parameter(description = "检验结果信息")
            LabResult labResult) {
        return ResponseEntity.ok(labResultService.createLabResult(labResult));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新检验结果", description = "更新检验结果的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新检验结果"),
            @ApiResponse(responseCode = "404", description = "检验结果不存在")
    })
    public ResponseEntity<LabResult> updateLabResult(
            @PathVariable
            @Parameter(description = "检验结果ID")
            Long id,
            @RequestBody
            @Parameter(description = "检验结果信息")
            LabResult labResult) {
        return ResponseEntity.ok(labResultService.updateLabResult(id, labResult));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除检验结果", description = "删除指定的检验结果记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除检验结果"),
            @ApiResponse(responseCode = "404", description = "检验结果不存在")
    })
    public ResponseEntity<Void> deleteLabResult(
            @PathVariable
            @Parameter(description = "检验结果ID")
            Long id) {
        labResultService.deleteLabResult(id);
        return ResponseEntity.noContent().build();
    }
}
