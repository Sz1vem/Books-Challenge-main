package com.aluraChallenges.bukap.dto;

import java.util.List;
import java.util.Map;

public record BookDTO(
        int id,
        String title,
        List<AuthorDTO> authors,
        List<String> summaries,
        List<AuthorDTO> editors,
        List<AuthorDTO> translators,
        List<String> subjects,
        List<String> bookshelves,
        List<String> languages,
        boolean copyright,
        String media_type,
        Map<String, String> formats,
        int download_count
) {

}

