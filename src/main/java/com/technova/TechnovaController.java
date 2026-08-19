package com.technova;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TechnovaController {

    @GetMapping("/")
    public String home() {
        return "TECHNOVA Backend is Running Successfully!";
    }

    @GetMapping("/api/health")
    public String health() {
        return "Technova API is working!";
    }
}