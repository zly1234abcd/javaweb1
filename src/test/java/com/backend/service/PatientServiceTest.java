package com.backend.service;

import com.backend.entity.Patient;
import com.backend.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("患者服务单元测试")
class PatientServiceTest {
    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    private Patient testPatient;

    @BeforeEach
    void setUp() {
        testPatient = new Patient();
        testPatient.setId(1L);
        testPatient.setPatientCode("P001");
        testPatient.setFirstName("张");
        testPatient.setLastName("三");
        testPatient.setGender("M");
        testPatient.setDateOfBirth(LocalDate.of(1990, 1, 1));
        testPatient.setPhone("13800000000");
        testPatient.setEmail("test@example.com");
    }

    @Test
    @DisplayName("测试获取所有患者")
    void testGetAllPatients() {
        List<Patient> patients = Arrays.asList(testPatient);
        when(patientRepository.findAll()).thenReturn(patients);

        List<Patient> result = patientService.getAllPatients();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("张", result.get(0).getFirstName());
        verify(patientRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("测试根据ID获取患者")
    void testGetPatientById() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(testPatient));

        Optional<Patient> result = patientService.getPatientById(1L);

        assertTrue(result.isPresent());
        assertEquals("张", result.get().getFirstName());
        verify(patientRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("测试创建患者")
    void testCreatePatient() {
        when(patientRepository.save(any(Patient.class))).thenReturn(testPatient);

        Patient result = patientService.createPatient(testPatient);

        assertNotNull(result);
        assertEquals("P001", result.getPatientCode());
        verify(patientRepository, times(1)).save(any(Patient.class));
    }

    @Test
    @DisplayName("测试更新患者")
    void testUpdatePatient() {
        testPatient.setFirstName("李");
        when(patientRepository.findById(1L)).thenReturn(Optional.of(testPatient));
        when(patientRepository.save(any(Patient.class))).thenReturn(testPatient);

        Patient result = patientService.updatePatient(1L, testPatient);

        assertEquals("李", result.getFirstName());
        verify(patientRepository, times(1)).save(any(Patient.class));
    }

    @Test
    @DisplayName("测试删除患者")
    void testDeletePatient() {
        doNothing().when(patientRepository).deleteById(1L);

        patientService.deletePatient(1L);

        verify(patientRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("测试搜索患者")
    void testSearchPatients() {
        List<Patient> patients = Arrays.asList(testPatient);
        when(patientRepository.findByFirstNameContainingOrLastNameContaining("张", "张"))
                .thenReturn(patients);

        List<Patient> result = patientService.searchPatients("张");

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(patientRepository, times(1)).findByFirstNameContainingOrLastNameContaining("张", "张");
    }
}
