package com.library;

import java.io.*;
import java.util.*;

public class LibraryManager implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    public ArrayList<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        for (Book b : books) {
            if (b.id == book.id) {
                return false;
            }
        }
        books.add(book);
        return true;
    }

    public boolean deleteBook(int id) {
        return books.removeIf(b -> b.id == id);
    }

    public Book searchById(int id) {
        for (Book b : books) {
            if (b.id == id) {
                return b;
            }
        }
        return null;
    }

    public ArrayList<Book> searchByTitle(String keyword) {
        ArrayList<Book> results = new ArrayList<>();
        
        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }
        
        keyword = keyword.toLowerCase();
        
        for (Book b : books) {
            if (b.title != null && b.title.toLowerCase().contains(keyword)) {
                results.add(b);
            }
        }
        return results;
    }
    
    public ArrayList<Book> searchByAuthor(String keyword) {
        ArrayList<Book> results = new ArrayList<>();
        
        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }
        
        keyword = keyword.toLowerCase();
        
        for (Book b : books) {
            if (b.author != null && b.author.toLowerCase().contains(keyword)) {
                results.add(b);
            }
        }
        return results;
    }
    
    public ArrayList<Book> searchByGenre(String genre) {
        ArrayList<Book> results = new ArrayList<>();
        
        if (genre == null || genre.trim().isEmpty()) {
            return results;
        }
        
        for (Book b : books) {
            if (b.genre != null && b.genre.equalsIgnoreCase(genre)) {
                results.add(b);
            }
        }
        return results;
    }

    public void sortByTitle() {
        books.sort(Comparator.comparing(b -> b.title.toLowerCase()));
    }

    public void sortById() {
        books.sort(Comparator.comparingInt(b -> b.id));
    }
    
    public void sortByAuthor() {
        books.sort(Comparator.comparing(b -> b.author.toLowerCase()));
    }
    
    public void sortByAvailability() {
        books.sort(Comparator.comparing(b -> b.available ? 0 : 1));
    }

    public boolean borrowBook(int id) {
        Book b = searchById(id);
        if (b != null && b.available) {
            b.available = false;
            return true;
        }
        return false;
    }

    public boolean returnBook(int id) {
        Book b = searchById(id);
        if (b != null && !b.available) {
            b.available = true;
            return true;
        }
        return false;
    }
    
    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> available = new ArrayList<>();
        for (Book b : books) {
            if (b.available) {
                available.add(b);
            }
        }
        return available;
    }
    
    public ArrayList<Book> getBorrowedBooks() {
        ArrayList<Book> borrowed = new ArrayList<>();
        for (Book b : books) {
            if (!b.available) {
                borrowed.add(b);
            }
        }
        return borrowed;
    }

    public String getAllBooks() {
        if (books.isEmpty()) {
            return "No books available in the library.\n";
        }
        
        StringBuilder sb = new StringBuilder();
        for (Book b : books) {
            sb.append(b).append("\n");
        }
        return sb.toString();
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter("books.txt")) {
            for (Book b : books) {
                pw.println(b.id + ";" + b.title + ";" + b.author + ";" + b.genre + ";" + b.available);
            }
            System.out.println("✓ Books saved to file successfully!");
        } catch (IOException e) {
            System.err.println("✗ Error saving to file: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        books.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(";");
                books.add(new Book(
                    Integer.parseInt(d[0]),
                    d[1],
                    d[2],
                    d[3],
                    Boolean.parseBoolean(d[4])
                ));
                count++;
            }
            System.out.println("✓ Loaded " + count + " books from file!");
        } catch (IOException e) {
            System.out.println("ℹ No existing file found. Starting with empty library.");
        }
    }
    
    public int getTotalBooks() {
        return books.size();
    }
    
    public int getAvailableBooksCount() {
        return (int) books.stream().filter(b -> b.available).count();
    }
    
    public int getBorrowedBooksCount() {
        return (int) books.stream().filter(b -> !b.available).count();
    }
}