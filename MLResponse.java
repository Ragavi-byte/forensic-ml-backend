package com.example.crimeanalytics.dto;

import java.util.List;
import java.util.Map;

public class MLResponse {

    private int totalCases;
    private int uniquePatterns;
    private List<Integer> clusterLabels;
    private List<List<Double>> similarityMatrix;

    // getters & setters
    public int getTotalCases() { return totalCases; }
    public void setTotalCases(int totalCases) { this.totalCases = totalCases; }

    public int getUniquePatterns() { return uniquePatterns; }
    public void setUniquePatterns(int uniquePatterns) { this.uniquePatterns = uniquePatterns; }

    public List<Integer> getClusterLabels() { return clusterLabels; }
    public void setClusterLabels(List<Integer> clusterLabels) { this.clusterLabels = clusterLabels; }

    public List<List<Double>> getSimilarityMatrix() { return similarityMatrix; }
    public void setSimilarityMatrix(List<List<Double>> similarityMatrix) { this.similarityMatrix = similarityMatrix; }
}
