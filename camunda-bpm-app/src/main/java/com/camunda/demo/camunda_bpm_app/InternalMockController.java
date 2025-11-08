package com.camunda.demo.camunda_bpm_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class InternalMockController {

    @GetMapping("/internal-api/health")
    public Map<String, String> getHealthStatus() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Internal Mock API");
        return response;
    }
}
