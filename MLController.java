package com.example.crimeanalytics.controller;

import com.example.crimeanalytics.service.MLServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ml")
public class MLController {

    @Autowired
    private MLServiceClient mlServiceClient;

    @GetMapping("/analyze")
    public Map<String, Object> analyzeAllCases() {
        return mlServiceClient.analyze(Map.of());
    }

    @GetMapping("/cluster")
    public Map<String, Object> clusterCases() {
        return mlServiceClient.cluster();
    }

    @PostMapping("/compare")
    public Map<String, Object> compareCases(@RequestBody Map<String, Object> payload) {
        return mlServiceClient.compare(payload);
    }

    @GetMapping("/trends")
    public Map<String, Object> crimeTrends() {
        return mlServiceClient.trends();
    }

    @GetMapping("/weapons")
    public Map<String, Object> weaponAnalysis() {
        return mlServiceClient.weapons();
    }

    @PostMapping("/addCase")
    public Map<String, Object> addCase(@RequestBody Map<String, Object> caseData) {
        return mlServiceClient.addCase(caseData);
    }

    // ML Health check
    @GetMapping("/ml-health")
    public Map<String, Object> mlHealth() {
        return mlServiceClient.mlHealth();
    }
}
