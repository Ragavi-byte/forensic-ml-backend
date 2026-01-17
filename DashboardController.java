package com.example.crimeanalytics.controller;

import com.example.crimeanalytics.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // 5) Dashboard summary
    @GetMapping("/summary")
    public Map<String, Object> summary() {
        return dashboardService.getSummary();
    }

    // 5) Crime trend (time vs area)
    @GetMapping("/crime-trend")
    public Map<String, Object> crimeTrend(
            @RequestParam String location) {
        return dashboardService.getCrimeTrend(location);
    }

    // 5) Weapon type analysis
    @GetMapping("/weapon-analysis")
    public Map<String, Object> weaponAnalysis() {
        return dashboardService.getWeaponAnalysis();
    }
}
