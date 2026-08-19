package com.technova;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceController {

    @GetMapping("/api/services")
    public String services() {
        return """
                TECHNOVA SERVICES

                1. Digital Engineering
                2. Cloud Solutions
                3. Data & Analytics
                4. Artificial Intelligence
                5. Quality Engineering
                6. UI/UX Design
                """;
    }
}