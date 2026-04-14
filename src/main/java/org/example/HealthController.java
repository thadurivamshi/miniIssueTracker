package org.example;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes a basic health endpoint for service liveness checks.
 */
@RestController
public class HealthController {

    /**
     * Returns the current service health status.
     *
     * @return a simple health payload with status and service name
     */
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "miniIssueTracker");
    }
}