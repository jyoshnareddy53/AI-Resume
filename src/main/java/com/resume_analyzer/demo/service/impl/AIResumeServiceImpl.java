package com.resume_analyzer.demo.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.resume_analyzer.demo.service.AIResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AIResumeServiceImpl implements AIResumeService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private String askGemini(String prompt) {

        try {

            String url =
                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                            + apiKey;

            Map<String, Object> requestBody =
                    Map.of(
                            "contents",
                            List.of(
                                    Map.of(
                                            "parts",
                                            List.of(
                                                    Map.of(
                                                            "text",
                                                            prompt
                                                    )
                                            )
                                    )
                            )
                    );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request =
                    new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            request,
                            String.class
                    );

            JsonNode root =
                    objectMapper.readTree(response.getBody());

            return root
                    .path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

        } catch (Exception e) {

            e.printStackTrace();

            return "Error generating AI response: "
                    + e.getMessage();
        }
    }

    @Override
    public String generateSummary(String resumeText) {

        String prompt =
                """
                Generate a professional resume summary
                in 4-5 lines.

                Resume:
                                
                %s
                """.formatted(resumeText);

        return askGemini(prompt);
    }

    @Override
    public String suggestMissingSkills(String resumeText) {

        String prompt =
                """
                Analyze this resume.

                Suggest missing technical skills
                that can improve ATS score.

                Return only skill names.

                Resume:
                                
                %s
                """.formatted(resumeText);

        return askGemini(prompt);
    }

    @Override
    public String predictJobRole(String resumeText) {

        String prompt =
                """
                Predict the most suitable job role
                for this candidate.

                Resume:
                                
                %s
                """.formatted(resumeText);

        return askGemini(prompt);
    }

    @Override
    public String generateInterviewQuestions(String resumeText) {

        String prompt =
                """
                Generate 10 interview questions
                based on this resume.

                Resume:
                                
                %s
                """.formatted(resumeText);

        return askGemini(prompt);
    }
}