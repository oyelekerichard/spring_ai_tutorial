package com.podeum.spring_ai_tutorial.dtos;

import java.util.List;

public record ProjectIdeas(
        String title,
        String description,
        String dificulty,
        List<String> skillsLearned
) {
}
