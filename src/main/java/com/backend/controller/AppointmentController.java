package com.backend.controller;

import com.backend.entity.Appointment;
import com.backend.service.AppointmentService;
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
@RequestMapping("/appointments")
@CrossOrigin(origins = "*")
@Tag(name = "预约管理", description = "患者预约相关接口")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    @Operation(summary = "获取所有预约", description = "获取系统中所有的预约信息列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取预约列表")
    })
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取预约", description = "通过预约ID获取预约详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取预约信息"),
            @ApiResponse(responseCode = "404", description = "预约不存在")
    })
    public ResponseEntity<Appointment> getAppointment(
            @PathVariable
            @Parameter(description = "预约ID")
            Long id) {
        return appointmentService.getAppointmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "获取患者预约", description = "根据患者ID获取该患者的所有预约")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取患者预约列表")
    })
    public ResponseEntity<List<Appointment>> getAppointmentsByPatient(
            @PathVariable
            @Parameter(description = "患者ID")
            Long patientId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByPatient(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "获取医生预约", description = "根据医生ID获取该医生的所有预约")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取医生预约列表")
    })
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctor(
            @PathVariable
            @Parameter(description = "医生ID")
            Long doctorId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByDoctor(doctorId));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "按状态获取预约", description = "根据预约状态获取预约列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功获取预约列表")
    })
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus(
            @PathVariable
            @Parameter(description = "预约状态")
            String status) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByStatus(status));
    }

    @PostMapping
    @Operation(summary = "创建预约", description = "创建新的预约记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功创建预约"),
            @ApiResponse(responseCode = "400", description = "请求参数不正确")
    })
    public ResponseEntity<Appointment> createAppointment(
            @RequestBody
            @Parameter(description = "预约信息")
            Appointment appointment) {
        return ResponseEntity.ok(appointmentService.createAppointment(appointment));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新预约", description = "更新预约的详细信息")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功更新预约"),
            @ApiResponse(responseCode = "404", description = "预约不存在")
    })
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable
            @Parameter(description = "预约ID")
            Long id,
            @RequestBody
            @Parameter(description = "预约信息")
            Appointment appointment) {
        return ResponseEntity.ok(appointmentService.updateAppointment(id, appointment));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除预约", description = "删除指定的预约记录")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "成功删除预约"),
            @ApiResponse(responseCode = "404", description = "预约不存在")
    })
    public ResponseEntity<Void> deleteAppointment(
            @PathVariable
            @Parameter(description = "预约ID")
            Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }
}
