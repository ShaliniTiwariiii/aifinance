package org.example.aifinance.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.example.aifinance.model.Expense;
import org.example.aifinance.repository.ExpenseRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final ExpenseRepository expenseRepository;

    public GeminiService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    private final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";

    public Expense analyzeAndSaveExpense(String userInput) {

        RestTemplate restTemplate = new RestTemplate();

        ObjectMapper objectMapper = new ObjectMapper();

        // Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-goog-api-key", apiKey);

        // Prompt
        String prompt = """
                Extract expense details from the text.
                Return ONLY valid JSON.

                Example:
                {
                  "amount": 500,
                  "category": "Food",
                  "description": "Pizza"
                }

                User Input:
                """ + userInput;

        // Request Body
        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of(
                                "parts", List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(requestBody, headers);

        // API Call
        ResponseEntity<String> responseEntity =
                restTemplate.exchange(
                        GEMINI_URL,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

        String response = responseEntity.getBody();

        try {

            JsonNode jsonNode = objectMapper.readTree(response);

            String aiText = jsonNode
                    .path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

            // Clean markdown
            aiText = aiText
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            Expense expense =
                    objectMapper.readValue(aiText, Expense.class);

            expense.setDate(LocalDateTime.now());

            return expenseRepository.save(expense);

        } catch (Exception e) {
            throw new RuntimeException(
                    "AI Parsing failed: " + e.getMessage()
            );
        }
    }
}