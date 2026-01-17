package com.example.crimeanalytics.controller;

import com.example.crimeanalytics.service.MLServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/analysis")
public class AnalysisController {

    @Autowired
    private MLServiceClient mlServiceClient;

    // Case link analysis
    @PostMapping("/case-link")
    public Map<String, Object> caseLinkAnalysis(@RequestBody Map<String, Object> payload) {
        return mlServiceClient.analyze(payload);
    }

    // Compare two cases
    @PostMapping("/compare")
    public Map<String, Object> compareCases(@RequestBody Map<String, Object> payload) {
        return mlServiceClient.compare(payload);
    }

    // ML Health check for analysis
    @GetMapping("/ml-health")
    public Map<String, Object> mlHealth() {
        return mlServiceClient.mlHealth();
    }
}
