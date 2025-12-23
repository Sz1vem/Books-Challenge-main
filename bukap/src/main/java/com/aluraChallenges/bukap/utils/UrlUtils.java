package com.aluraChallenges.bukap.utils;

import java.net.URI;

import java.util.Arrays;
import java.util.Optional;

public class UrlUtils {

    public static Optional<Integer> extractPage(String url) {
        try {
            URI uri = URI.create(url);
            String query = uri.getQuery(); // page=2 o languages=es,en&page=2

            if (query == null) return Optional.empty();

            return Arrays.stream(query.split("&"))
                    .map(param -> param.split("="))
                    .filter(p -> p.length == 2 && p[0].equals("page"))
                    .map(p -> Integer.parseInt(p[1]))
                    .findFirst();

        } catch (Exception e) {
            return Optional.empty();
        }
    }

}

