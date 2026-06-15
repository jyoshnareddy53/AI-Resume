package com.resume_analyzer.demo.service;

import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {

    String extractText(MultipartFile file);

    String extractTextFromUrl(String url);
}