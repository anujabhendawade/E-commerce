package com.aadiandjava.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aadiandjava.dto.ProductDescriptionRequest;
import com.aadiandjava.service.impl.GeminiService;

@RestController
@RequestMapping("/api/ai")
public class AIController {

	 private final GeminiService geminiService;

	    public AIController(GeminiService geminiService) {
	        this.geminiService = geminiService;
	    }

	    //localhost:8080/api/ai/generate-description
	    @PostMapping("/generate-description")
	    public String generateDescription(
	            @RequestBody ProductDescriptionRequest request) {

	        return geminiService.generateDescription(request);
	    }
}
