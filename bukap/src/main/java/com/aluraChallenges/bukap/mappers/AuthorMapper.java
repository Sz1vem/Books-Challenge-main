package com.aluraChallenges.bukap.mappers;

import com.aluraChallenges.bukap.dto.AuthorDTO;
import com.aluraChallenges.bukap.models.Author;

import java.util.List;

public class AuthorMapper {

    public static Author toAuthor(AuthorDTO dto) {
        if (dto == null) return null;

        return new Author(
                dto.name(),
                dto.birth_year(),
                dto.death_year()
        );
    }

    public static List<Author> toAuthors(List<AuthorDTO> dtos) {
        if (dtos == null) return List.of();

        return dtos.stream()
                .map(AuthorMapper::toAuthor)
                .toList();
    }
}

