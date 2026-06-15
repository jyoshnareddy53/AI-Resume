package com.resume_analyzer.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ResumeAnalysisResponse {
    private List<String> skills;
    private int atsScore;
    private List<String> matchedKeywords;
}
