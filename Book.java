package com.library;

import java.io.Serializable;

public class Book implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    public int id;
    public String title;
    public String author;
    public String genre;
    public boolean available;

    public Book(int id, String title, String author, String genre, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("ID: %-8d | Title: %-30s | Author: %-20s | Genre: %-15s | Status: %s",
                            id, 
                            truncate(title, 30), 
                            truncate(author, 20), 
                            truncate(genre, 15),
                            available ? "✓ Available" : "✗ Borrowed");
    }
    
    // Helper method for table formatting
    public String[] toTableRow() {
        return new String[]{
            String.valueOf(id),
            title,
            author,
            genre,
            available ? "Available" : "Borrowed"
        };
    }
    
    private String truncate(String str, int length) {
        if (str == null) return "";
        if (str.length() <= length) return str;
        return str.substring(0, length - 3) + "...";
    }
}