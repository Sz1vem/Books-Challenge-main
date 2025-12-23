package com.aluraChallenges.bukap.services;

import com.aluraChallenges.bukap.dto.BookDTO;

import java.util.IntSummaryStatistics;
import java.util.List;

public class StatisticsService {

    public IntSummaryStatistics calculateDownloadStats(List<BookDTO> books) {
        return books.stream()
                .mapToInt(BookDTO::download_count)
                .summaryStatistics();
    }
}

