package com.aadiandjava.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.aadiandjava.dto.ProductDescriptionRequest;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class GeminiService {

	private final Client client;

    @Value("${gemini.model}")
    private String model;

    public GeminiService(Client client) {
        this.client = client;
    }

    public String generateDescription(
            ProductDescriptionRequest product) {

        String prompt = """
            Act as a professional e-commerce copywriter.

            Generate an attractive and SEO-friendly
            product description.

            Product Name: %s
            Category: %s
           

            Requirements:
            1. Write in simple English.
            2. Create an attractive introduction.
            3. Explain product features.
            4. Highlight customer benefits.
            5. Use SEO-friendly keywords naturally.
            6. Do not invent product specifications.
            7. Return only the product description.
            8. Maximum 700 characters.
            """.formatted(
                product.getProductName(),
                product.getCategory()
               
            );

        GenerateContentResponse response =
                client.models.generateContent(
                        model,
                        prompt,
                        null
                );

        return response.text();
    }
}
