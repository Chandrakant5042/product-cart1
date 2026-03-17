package com.basket.productapi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ChatService {

    @Value("${spring.ai.openai.api-key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String askAI(String message) {

        String url = "https://openrouter.ai/api/v1";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("HTTP-Referer", "http://localhost:8080");
        headers.add("X-Title", "Product AI Chat");

        String body = """
        {
          "model": "mistralai/mistral-small-3.1-24b-instruct:free",
          "messages": [
            {"role": "user", "content": "%s"}
          ]
        }
        """.formatted(message.replace("\"", "\\\""));

        HttpEntity<String> request = new HttpEntity<>(body, headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(url, request, String.class);

        return response.getBody();
    }
}