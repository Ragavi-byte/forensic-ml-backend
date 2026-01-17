package com.example.crimeanalytics.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "case_links")
@Getter
@Setter
public class CaseLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long caseAId;

    private Long caseBId;

    private String pattern; // ML-detected pattern / similarity

    private Double similarityScore;
}
