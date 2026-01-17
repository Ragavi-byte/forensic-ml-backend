package com.example.crimeanalytics.repository;

import com.example.crimeanalytics.model.CaseLink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CaseLinkRepository extends JpaRepository<CaseLink, Long> {

    @Query("SELECT DISTINCT c.pattern FROM CaseLink c")
    List<String> findDistinctPatterns();
}
