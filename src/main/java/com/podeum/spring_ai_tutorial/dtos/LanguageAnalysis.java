package com.podeum.spring_ai_tutorial.dtos;

import java.util.List;

public record LanguageAnalysis(

        String language,
        int popularityScore,       //   1- 10
        String primaryUseCase,
        List<String> topFrameworks,
        String learningDifficulty  // "Easy", "Medium" "Hard"
) {}
