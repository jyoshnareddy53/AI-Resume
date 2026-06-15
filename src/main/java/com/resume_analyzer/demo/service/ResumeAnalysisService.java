package com.resume_analyzer.demo.service;

import com.resume_analyzer.demo.dto.ResumeAnalysisResponse;

public interface ResumeAnalysisService {
    Object analyze(String resumeText);
}

