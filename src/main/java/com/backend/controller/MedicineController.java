package com.backend.controller;

import com.backend.entity.Medicine;
import com.backend.service.MedicineService;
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
@RequestMapping("/medicines")
@CrossOrigin(origins = "*")
@Tag(name = "药品管理", description = "医院药品相关接口")
public class MedicineController {
    @Autowired
    private MedicineService medicineService;

    @GetMapping
    @Operation(summary = "获取所有药品", description = "获取医院中所有药品的信息列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取药品列表")
    })
    public ResponseEntity<List<Medicine>> getAllMedicines() {
        return ResponseEntity.ok(medicineService.getAllMedicines());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取药品", description = "通过药品ID获取药品详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取药品信息"),
            @ApiResponse(responseCode = "404", description = "药品不存在")
    })
    public ResponseEntity<Medicine> getMedicine(
            @PathVariable
            @Parameter(description = "药品ID")
            Long id) {
        return medicineService.getMedicineById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "根据名称获取药品", description = "通过药品名称获取药品信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取药品信息"),
            @ApiResponse(responseCode = "404", description = "药品不存在")
    })
    public ResponseEntity<Medicine> getMedicineByName(
            @PathVariable
            @Parameter(description = "药品名称")
            String name) {
        return medicineService.getMedicineByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "创建药品", description = "创建新的药品记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建药品"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<Medicine> createMedicine(
            @RequestBody
            @Parameter(description = "药品信息")
            Medicine medicine) {
        return ResponseEntity.ok(medicineService.createMedicine(medicine));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新药品", description = "更新药品的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新药品"),
            @ApiResponse(responseCode = "404", description = "药品不存在")
    })
    public ResponseEntity<Medicine> updateMedicine(
            @PathVariable
            @Parameter(description = "药品ID")
            Long id,
            @RequestBody
            @Parameter(description = "药品信息")
            Medicine medicine) {
        return ResponseEntity.ok(medicineService.updateMedicine(id, medicine));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除药品", description = "删除指定的药品记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除药品"),
            @ApiResponse(responseCode = "404", description = "药品不存在")
    })
    public ResponseEntity<Void> deleteMedicine(
            @PathVariable
            @Parameter(description = "药品ID")
            Long id) {
        medicineService.deleteMedicine(id);
        return ResponseEntity.noContent().build();
    }
}
