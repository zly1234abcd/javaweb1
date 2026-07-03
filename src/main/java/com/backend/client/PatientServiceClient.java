package com.backend.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "patient-service", url = "http://localhost:8080")
public interface PatientServiceClient {

    @GetMapping("/api/patients")
    String getAllPatients();
}
