
package com.resumematcher.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResumeMatchingServiceTest {

    private final ResumeMatchingService matchingService =
            new ResumeMatchingService();

    @Test
    void shouldCalculate75PercentScore() {

        String requiredSkills =
                "Java, OOP, SQL, Spring Boot";

        String resumeText =
                "I have knowledge of Java, OOP and SQL. " +
                        "I have worked with database management.";

        double score = matchingService.calculateScore(
                requiredSkills,
                resumeText
        );

        assertEquals(75.0, score, 0.001);
    }
}
