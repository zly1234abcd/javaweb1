package com.backend.service;

import com.backend.entity.Appointment;
import com.backend.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Cacheable(value = "appointments", key = "'all'")
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Cacheable(value = "appointment", key = "#id")
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    @Cacheable(value = "appointments", key = "#patientId")
    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    @Cacheable(value = "appointments", key = "#doctorId")
    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    @CacheEvict(value = {"appointments", "appointment"}, allEntries = true)
    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    @CacheEvict(value = {"appointments", "appointment"}, allEntries = true)
    public Appointment updateAppointment(Long id, Appointment details) {
        return appointmentRepository.findById(id).map(appt -> {
            appt.setStatus(details.getStatus());
            appt.setReason(details.getReason());
            appt.setAppointmentDate(details.getAppointmentDate());
            return appointmentRepository.save(appt);
        }).orElseThrow(() -> new RuntimeException("预约不存在"));
    }

    @CacheEvict(value = {"appointments", "appointment"}, allEntries = true)
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    public List<Appointment> getAppointmentsByStatus(String status) {
        return appointmentRepository.findByStatus(status);
    }

    public List<Appointment> getAppointmentsByDateRange(LocalDateTime start, LocalDateTime end) {
        return appointmentRepository.findByAppointmentDateBetween(start, end);
    }
}
