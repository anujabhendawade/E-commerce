package com.aadiandjava.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.genai.Client;

@Configuration
public class GeminiConfig {

	@Bean
    public Client geminiClient(
            @org.springframework.beans.factory.annotation.Value("${gemini.api-key}") String apiKey) {

        return Client.builder()
                .apiKey(apiKey)
                .build();
    }
}

