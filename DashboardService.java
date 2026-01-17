package com.example.crimeanalytics.service;

import com.example.crimeanalytics.repository.CaseLinkRepository;
import com.example.crimeanalytics.repository.CaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private CaseRepository caseRepository;

    @Autowired
    private CaseLinkRepository caseLinkRepository;

    // 5) Dashboard summary
    public Map<String, Object> getSummary() {

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalCases", caseRepository.count());
        summary.put("linkedCases", caseLinkRepository.count());
        summary.put("uniquePatterns", caseLinkRepository.findDistinctPatterns());

        return summary;
    }

    // 5) Crime trend (time vs area)
    public Map<String, Object> getCrimeTrend(String location) {

        Map<String, Object> trend = new HashMap<>();
        trend.put("location", location);
        trend.put("cases", caseRepository.findByLocation(location));

        return trend;
    }

    // 5) Weapon type analysis
    public Map<String, Object> getWeaponAnalysis() {

        Map<String, Object> weaponData = new HashMap<>();
        weaponData.put("weaponStats",
                caseRepository.countByWeaponType());

        return weaponData;
    }
}
