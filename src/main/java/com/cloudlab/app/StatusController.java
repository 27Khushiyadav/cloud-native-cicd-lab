package com.cloudlab.app;

import java.time.Instant;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/api/v1/status")
    public Map<String, Object> getStatus() {
        return Map.of(
            "application", "cloud-native-cicd-lab",
            "status", "UP",
            "message", "Application is running successfully",
            "timestamp", Instant.now().toString()
        );
    }

    @GetMapping("/healthz")
    public Map<String, String> healthCheck() {
        return Map.of("status", "OK");
    }
}
