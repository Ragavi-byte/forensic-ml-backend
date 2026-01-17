package com.example.crimeanalytics.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "crime_cases")
@Getter
@Setter
public class CrimeCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String murderId;

    private String title;

    private String crimeType; // Homicide, Sexual, Robbery, Kidnapping, etc.

    @Column(length = 2000)
    private String description;

    private String location;

    private String weaponType;

    private LocalDateTime createdAt = LocalDateTime.now();
}
