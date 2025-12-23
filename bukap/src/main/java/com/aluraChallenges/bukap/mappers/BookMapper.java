package com.aluraChallenges.bukap.mappers;

import com.aluraChallenges.bukap.dto.BookDTO;
import com.aluraChallenges.bukap.models.Book;


public class BookMapper {

    public static Book toBook(BookDTO dto) {
        if (dto == null) return null;

        return new Book(
                dto.id(),
                dto.title(),
                AuthorMapper.toAuthors(dto.authors()),
                dto.summaries(),
                AuthorMapper.toAuthors(dto.editors()),
                AuthorMapper.toAuthors(dto.translators()),
                dto.subjects(),
                dto.bookshelves(),
                dto.languages(),
                dto.copyright(),
                dto.media_type(),
                dto.formats(),
                dto.download_count()
        );
    }


}
