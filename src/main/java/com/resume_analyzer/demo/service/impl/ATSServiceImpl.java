package com.resume_analyzer.demo.service.impl;

import com.resume_analyzer.demo.service.ATSService;
import org.springframework.stereotype.Service;

@Service
public class ATSServiceImpl
        implements ATSService {

    @Override
    public int calculateATS(String text) {

        int score = 0;

        if(text.contains("Experience"))
            score += 25;

        if(text.contains("Education"))
            score += 25;

        if(text.contains("Skills"))
            score += 25;

        if(text.contains("Projects"))
            score += 25;

        return score;
    }
}
