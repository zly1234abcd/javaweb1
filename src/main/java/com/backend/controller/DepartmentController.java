package com.backend.controller;

import com.backend.entity.Department;
import com.backend.service.DepartmentService;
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
@RequestMapping("/departments")
@CrossOrigin(origins = "*")
@Tag(name = "科室管理", description = "医院科室相关接口")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    @Operation(summary = "获取所有科室", description = "获取医院中所有科室的信息列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取科室列表")
    })
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取科室", description = "通过科室ID获取科室详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取科室信息"),
            @ApiResponse(responseCode = "404", description = "科室不存在")
    })
    public ResponseEntity<Department> getDepartment(
            @PathVariable
            @Parameter(description = "科室ID")
            Long id) {
        return departmentService.getDepartmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "创建科室", description = "创建新的科室记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建科室"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<Department> createDepartment(
            @RequestBody
            @Parameter(description = "科室信息")
            Department department) {
        return ResponseEntity.ok(departmentService.createDepartment(department));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新科室", description = "更新科室的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新科室"),
            @ApiResponse(responseCode = "404", description = "科室不存在")
    })
    public ResponseEntity<Department> updateDepartment(
            @PathVariable
            @Parameter(description = "科室ID")
            Long id,
            @RequestBody
            @Parameter(description = "科室信息")
            Department department) {
        return ResponseEntity.ok(departmentService.updateDepartment(id, department));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除科室", description = "删除指定的科室记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除科室"),
            @ApiResponse(responseCode = "404", description = "科室不存在")
    })
    public ResponseEntity<Void> deleteDepartment(
            @PathVariable
            @Parameter(description = "科室ID")
            Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
