package com.example.crimeanalytics.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/settings")
public class SettingsController {

    // 8) Get settings
    @GetMapping
    public Map<String, Object> getSettings() {
        return Map.of(
                "notifications", true,
                "appearance", "dark"
        );
    }

    // 8) Save settings
    @PostMapping
    public String saveSettings(@RequestBody Map<String, Object> settings) {
        // Persist settings later
        return "Settings saved successfully";
    }
}
