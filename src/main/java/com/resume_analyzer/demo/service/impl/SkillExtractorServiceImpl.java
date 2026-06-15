package com.resume_analyzer.demo.service.impl;

import com.resume_analyzer.demo.service.SkillExtractorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class SkillExtractorServiceImpl
        implements SkillExtractorService {

    private static final List<String> SKILLS = Arrays.asList(
            "java",
            "spring",
            "spring boot",
            "sql",
            "mysql",
            "postgresql",
            "html",
            "css",
            "javascript",
            "react",
            "angular",
            "aws",
            "docker",
            "kubernetes",
            "git"
    );
    @Override
    public List<String> extractSkills(@org.jetbrains.annotations.NotNull String text) {

        List<String> foundSkills = new ArrayList<>();

        String lowerText = text.toLowerCase();

        for (String skill : SKILLS) {
            if (lowerText.contains(skill)) {
                foundSkills.add(skill);
            }
        }
        return foundSkills;
    }
}
