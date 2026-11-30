
package com.resumematcher.service;

import org.springframework.stereotype.Service;

@Service
public class ResumeMatchingService {

    public double calculateScore(
            String requiredSkills,
            String resumeText) {

        if (requiredSkills == null || requiredSkills.isBlank()
                || resumeText == null || resumeText.isBlank()) {
            return 0.0;
        }

        String[] skills = requiredSkills.split(",");
        String resume = resumeText.toLowerCase();

        int matchedSkills = 0;

        for (String skill : skills) {
            String cleanedSkill = skill.trim().toLowerCase();

            if (!cleanedSkill.isEmpty()
                    && resume.contains(cleanedSkill)) {
                matchedSkills++;
            }
        }

        return (matchedSkills * 100.0) / skills.length;
    }
}
