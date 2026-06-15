package com.resume_analyzer.demo.service.impl;

import com.resume_analyzer.demo.service.KeywordMatchingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

@Service
public class KeywordMatchingServiceImpl
        implements KeywordMatchingService {

    private static final List<String> JOB_KEYWORDS = Arrays.asList(
            "java",
            "spring boot",
            "microservices",
            "sql",
            "docker"
    );

    @Override
    public List<String> matchKeywords(String text) {

        List<String> matched = new ArrayList<>();

        String lowerText = text.toLowerCase();

        for(String keyword : JOB_KEYWORDS) {

            if(lowerText.contains(keyword)) {
                matched.add(keyword);
            }
        }

        return matched;
    }
}
