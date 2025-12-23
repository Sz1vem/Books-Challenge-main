package com.aluraChallenges.bukap.models;

import java.util.List;
import java.util.Map;

public class Book {
    private int id;
    private String title;
    private List<Author> authors;
    private List<String> summaries;
    private List<Author> editors;
    private List<Author> translators;
    private List<String> subjects;
    private List<String> bookshelves;
    private List<String> languages;
    private boolean copyright;
    private String mediaType;
    private Map<String, String> formats;  // clave = tipo MIME, valor = URL
    private int downloadCount;

    public Book(int id, String title, List<Author> authors, List<String> summaries, List<Author> editors, List<Author> translators, List<String> subjects, List<String> bookshelves, List<String> languages, boolean copyright, String mediaType, Map<String, String> formats, int downloadCount) {
        this.id = id;
        this.title = title;
        this.authors = authors;
        this.summaries = summaries;
        this.editors = editors;
        this.translators = translators;
        this.subjects = subjects;
        this.bookshelves = bookshelves;
        this.languages = languages;
        this.copyright = copyright;
        this.mediaType = mediaType;
        this.formats = formats;
        this.downloadCount = downloadCount;
    }


    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public List<String> getSummaries() {
        return summaries;
    }

    public List<Author> getEditors() {
        return editors;
    }

    public List<Author> getTranslators() {
        return translators;
    }

    public List<String> getSubjects() {
        return subjects;
    }

    public List<String> getBookshelves() {
        return bookshelves;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public boolean isCopyright() {
        return copyright;
    }

    public String getMedia_type() {
        return mediaType;
    }

    public Map<String, String> getFormats() {
        return formats;
    }

    public int getDownloadCount() {
        return downloadCount;
    }

    @Override
    public String toString() {
        return
                "id=" + id +
                ", title='" + title + '\'' +
                ", authors=" + authors +
                ", summaries=" + summaries +
                ", editors=" + editors +
                ", translators=" + translators +
                ", subjects=" + subjects +
                ", bookshelves=" + bookshelves +
                ", languages=" + languages +
                ", copyright=" + copyright +
                ", mediaType='" + mediaType + '\'' +
                ", formats=" + formats +
                ", downloadCount=" + downloadCount;
    }
}

