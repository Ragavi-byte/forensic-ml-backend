package com.example.crimeanalytics.service;

import com.example.crimeanalytics.dto.CaseUploadRequest;
import com.example.crimeanalytics.model.CrimeCase;
import com.example.crimeanalytics.repository.CaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CaseService {

    @Autowired
    private CaseRepository caseRepository;

    public CrimeCase uploadCase(CaseUploadRequest request) {

        CrimeCase crimeCase = new CrimeCase();
        crimeCase.setMurderId(request.getMurderId());
        crimeCase.setTitle(request.getTitle());
        crimeCase.setCrimeType(request.getCrimeType());
        crimeCase.setDescription(request.getDescription());
        crimeCase.setLocation(request.getLocation());
        crimeCase.setWeaponType(request.getWeaponType());

        return caseRepository.save(crimeCase);
    }

    public List<CrimeCase> getAllCases() {
        return caseRepository.findAll();
    }

    public CrimeCase getCaseById(Long id) {
        return caseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Case not found"));
    }
}
