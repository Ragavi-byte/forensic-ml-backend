package com.example.crimeanalytics.repository;

import com.example.crimeanalytics.model.CrimeCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface CaseRepository extends JpaRepository<CrimeCase, Long> {

    List<CrimeCase> findByLocation(String location);

    @Query("SELECT c.weaponType, COUNT(c) FROM CrimeCase c GROUP BY c.weaponType")
    List<Object[]> countByWeaponType();
}
