package com.example.javaproject.model;

/**
 * Simple POJO representing a quote.  Each quote has a piece of text and
 * the name of the author.  This class is immutable after construction,
 * exposing only getters for its fields.
 */
public class Quote {
    private final String text;
    private final String author;

    public Quote(String text, String author) {
        this.text = text;
        this.author = author;
    }

    public String getText() {
        return text;
    }

    public String getAuthor() {
        return author;
    }
}