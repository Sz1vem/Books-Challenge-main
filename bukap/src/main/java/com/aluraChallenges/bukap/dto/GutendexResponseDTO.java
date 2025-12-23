package com.aluraChallenges.bukap.dto;

import java.util.List;

public record GutendexResponseDTO(
        int count,
        String next,
        String previous,
        List<BookDTO> results
) {}
