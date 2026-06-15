package com.resume_analyzer.demo.service.impl;

import com.resume_analyzer.demo.service.ResumeAnalysisService;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class ResumeAnalysisServiceImpl implements ResumeAnalysisService {

    @Override
    public Object analyze(String resumeText) {

        Map<String, Object> result = new HashMap<>();
        result.put("resumeText", resumeText);
        result.put("atsScore", 75);
        result.put("matchedKeywords", "Java, Spring Boot, SQL");

        return result;
    }
}