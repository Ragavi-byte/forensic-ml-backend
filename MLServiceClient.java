package com.example.crimeanalytics.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.Map;
import java.util.HashMap;

@Service
public class MLServiceClient {

    @Value("${ml.service.url}")
    private String mlServiceUrl;  // Loaded from application.yml

    private final RestTemplate restTemplate = new RestTemplate();

    /** Analyze a single case or payload */
    public Map<String, Object> analyze(Map<String, Object> payload) {
        return postToML(mlServiceUrl + "/analyze", payload);
    }

    /** Compare two cases */
    public Map<String, Object> compare(Map<String, Object> payload) {
        return postToML(mlServiceUrl + "/compare", payload);
    }

    /** Cluster all cases for ML insights */
    public Map<String, Object> cluster() {
        return postToML(mlServiceUrl + "/cluster", Map.of());
    }

    /** Crime trends */
    public Map<String, Object> trends() {
        return postToML(mlServiceUrl + "/trends", Map.of());
    }

    /** Weapon analysis */
    public Map<String, Object> weapons() {
        return postToML(mlServiceUrl + "/weapons", Map.of());
    }

    /** Add a new case */
    public Map<String, Object> addCase(Map<String, Object> caseData) {
        return postToML(mlServiceUrl + "/addCase", caseData);
    }

    /** Health check for ML server */
    public Map<String, Object> mlHealth() {
        try {
            Map<String, Object> result = postToML(mlServiceUrl + "/health", Map.of());
            result.putIfAbsent("status", "ML server reachable");
            return result;
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "ML server not reachable");
            error.put("errorDetails", e.getMessage());
            return error;
        }
    }

    /** Helper method to POST payload to ML API */
    private Map<String, Object> postToML(String url, Map<String, Object> payload) {
        try {
            // Log the payload
            System.out.println("Sending payload to ML: " + payload);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(payload, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

            Map<String, Object> body = response.getBody();
            System.out.println("Received ML response: " + body);

            return body != null ? body : Map.of("status", "success", "message", "ML responded with empty body");
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "ML server not reachable");
            error.put("errorDetails", e.getMessage());
            System.err.println("ML call error: " + e.getMessage());
            return error;
        }
    }
}
