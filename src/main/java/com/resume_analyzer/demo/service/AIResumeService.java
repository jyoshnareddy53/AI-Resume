package com.resume_analyzer.demo.service;

public interface AIResumeService {

    String generateSummary(String resumeText);

    String suggestMissingSkills(String resumeText);

    String predictJobRole(String resumeText);

    String generateInterviewQuestions(String resumeText);
}
