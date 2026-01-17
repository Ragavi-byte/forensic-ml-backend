package com.example.crimeanalytics.controller;

import com.example.crimeanalytics.dto.CaseUploadRequest;
import com.example.crimeanalytics.model.CrimeCase;
import com.example.crimeanalytics.service.CaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cases")
public class CaseController {

    @Autowired
    private CaseService caseService;

    // 3) Upload case
    @PostMapping("/upload")
    public CrimeCase uploadCase(@RequestBody CaseUploadRequest request) {
        return caseService.uploadCase(request);
    }

    // 6) Case list
    @GetMapping
    public List<CrimeCase> getAllCases() {
        return caseService.getAllCases();
    }

    // 6) Click case -> case details
    @GetMapping("/{id}")
    public CrimeCase getCaseById(@PathVariable Long id) {
        return caseService.getCaseById(id);
    }
}
