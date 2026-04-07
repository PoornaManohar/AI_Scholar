package com.example.demo.controller;

import com.example.demo.dto.AiRequest;
import com.example.demo.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import java.util.Collections;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:4200")
public class AiController {

    @Autowired
    private AiService aiService;

    @PostMapping("/generate")
    public ResponseEntity<Object> generateContent(@RequestBody Map<String, Object> requestBody) {
        Object response = aiService.forwardToGemini(requestBody);
        return ResponseEntity.ok(response);
    }
}
