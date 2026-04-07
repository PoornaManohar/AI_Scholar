package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import java.util.Map;

@Service
public class AiService {

    private final String geminiApiKey;
    private final RestTemplate restTemplate;

    public AiService() {
        Dotenv dotenv = Dotenv.load();
        this.geminiApiKey = dotenv.get("GEMINI_API_KEY");
        this.restTemplate = new RestTemplate();
    }

    public Object forwardToGemini(Map<String, Object> requestBody) {
        String apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + geminiApiKey;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, requestEntity, Map.class);
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Error calling Gemini API: " + e.getMessage());
            throw new RuntimeException("AI Backend Proxy Error. Gemini API Key may be missing from .env", e);
        }
    }
}
