package com.example.crimeanalytics.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "victims")
@Getter
@Setter
public class Victim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer age;

    private String gender;

    private String relationToCase;

    @ManyToOne
    @JoinColumn(name = "case_id")
    private CrimeCase crimeCase;
}
