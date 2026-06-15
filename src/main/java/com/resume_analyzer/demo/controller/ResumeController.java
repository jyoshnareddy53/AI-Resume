package com.resume_analyzer.demo.controller;

import com.resume_analyzer.demo.service.AIResumeService;
import com.resume_analyzer.demo.service.ResumeAnalysisService;
import com.resume_analyzer.demo.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ResumeController {

    private final ResumeService resumeService;
    private final ResumeAnalysisService analysisService;
    private final AIResumeService aiResumeService;

    /**
     * Upload Resume
     */
    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(
            @RequestParam("file") MultipartFile file) {

        try {

            // Extract resume text
            String extractedText =
                    resumeService.extractText(file);

            // Existing ATS Analysis
            Object analysis =
                    analysisService.analyze(extractedText);

            // AI Features
            String summary =
                    aiResumeService.generateSummary(extractedText);

            String missingSkills =
                    aiResumeService.suggestMissingSkills(extractedText);

            String predictedRole =
                    aiResumeService.predictJobRole(extractedText);

            String interviewQuestions =
                    aiResumeService.generateInterviewQuestions(extractedText);

            return ResponseEntity.ok(
                    new UploadResponse(
                            analysis,
                            summary,
                            missingSkills,
                            predictedRole,
                            interviewQuestions
                    )
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest()
                    .body("Error processing file: "
                            + e.getMessage());
        }
    }

    /**
     * Analyze Resume From URL
     */
    @PostMapping("/url")
    public ResponseEntity<?> analyzeResumeUrl(
            @RequestParam("url") String url) {

        try {

            String extractedText =
                    resumeService.extractTextFromUrl(url);

            Object analysis =
                    analysisService.analyze(extractedText);

            String summary =
                    aiResumeService.generateSummary(extractedText);

            String missingSkills =
                    aiResumeService.suggestMissingSkills(extractedText);

            String predictedRole =
                    aiResumeService.predictJobRole(extractedText);

            String interviewQuestions =
                    aiResumeService.generateInterviewQuestions(extractedText);

            return ResponseEntity.ok(
                    new UploadResponse(
                            analysis,
                            summary,
                            missingSkills,
                            predictedRole,
                            interviewQuestions
                    )
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest()
                    .body("Error processing URL: "
                            + e.getMessage());
        }
    }

    /**
     * Test Gemini Summary
     */
    @GetMapping("/test-ai")
    public ResponseEntity<String> testAI() {

        String sampleResume = """
                Java Developer

                Skills:
                Java
                Spring Boot
                MySQL
                REST API

                Experience:
                Developed backend applications using Spring Boot.
                Worked with REST APIs and MySQL.
                """;

        String summary =
                aiResumeService.generateSummary(sampleResume);

        return ResponseEntity.ok(summary);
    }

    /**
     * Test All AI Features
     */
    @GetMapping("/test-all-ai")
    public ResponseEntity<?> testAllAI() {

        String sampleResume = """
                Java Developer

                Skills:
                Java
                Spring Boot
                MySQL
                REST API

                Experience:
                Developed backend applications using Spring Boot.
                Worked with REST APIs and MySQL.
                """;

        return ResponseEntity.ok(
                Map.of(
                        "summary",
                        aiResumeService.generateSummary(sampleResume),

                        "missingSkills",
                        aiResumeService.suggestMissingSkills(sampleResume),

                        "predictedRole",
                        aiResumeService.predictJobRole(sampleResume),

                        "interviewQuestions",
                        aiResumeService.generateInterviewQuestions(sampleResume)
                )
        );
    }

    /**
     * Response DTO
     */
    public record UploadResponse(
            Object analysis,
            String summary,
            String missingSkills,
            String predictedRole,
            String interviewQuestions
    ) {
    }
}