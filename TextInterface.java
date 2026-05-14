package com.interfaces;

import com.library.Book;
import com.library.LibraryManager;
import java.util.Scanner;
import java.util.ArrayList;

public class TextInterface {
    
    private static LibraryManager manager;
    
    public static void run(Scanner scanner, LibraryManager libraryManager) {
        manager = libraryManager;
        
        while (true) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("          LIBRARY MANAGEMENT SYSTEM - TEXT MODE");
            System.out.println("=".repeat(70));
            System.out.println("┌────────────────────────────────────────────────────────────────────┐");
            System.out.println("│ 1. Add Book            │ 7. Borrow Book        │ 13. Sort by ID    │");
            System.out.println("│ 2. Delete Book         │ 8. Return Book        │ 14. Sort by Author│");
            System.out.println("│ 3. Search by ID        │ 9. Show All Books     │ 15. Sort by Status│");
            System.out.println("│ 4. Search by Title     │ 10. Show Available    │ 16. Save to File  │");
            System.out.println("│ 5. Search by Author    │ 11. Show Borrowed     │ 17. Load from File│");
            System.out.println("│ 6. Search by Genre     │ 12. Sort by Title     │ 18. Exit          │");
            System.out.println("└────────────────────────────────────────────────────────────────────┘");
            
            int option = readInt(scanner, "Choose option (1-18): ");
            
            switch (option) {
                case 1:
                    addBook(scanner);
                    break;
                case 2:
                    deleteBook(scanner);
                    break;
                case 3:
                    searchById(scanner);
                    break;
                case 4:
                    searchByTitle(scanner);
                    break;
                case 5:
                    searchByAuthor(scanner);
                    break;
                case 6:
                    searchByGenre(scanner);
                    break;
                case 7:
                    borrowBook(scanner);
                    break;
                case 8:
                    returnBook(scanner);
                    break;
                case 9:
                    displayAllBooks();
                    break;
                case 10:
                    displayAvailableBooks();
                    break;
                case 11:
                    displayBorrowedBooks();
                    break;
                case 12:
                    manager.sortByTitle();
                    System.out.println("✓ Books sorted by Title");
                    displayAllBooks();
                    break;
                case 13:
                    manager.sortById();
                    System.out.println("✓ Books sorted by ID");
                    displayAllBooks();
                    break;
                case 14:
                    manager.sortByAuthor();
                    System.out.println("✓ Books sorted by Author");
                    displayAllBooks();
                    break;
                case 15:
                    manager.sortByAvailability();
                    System.out.println("✓ Books sorted by Status");
                    displayAllBooks();
                    break;
                case 16:
                    manager.saveToFile();
                    break;
                case 17:
                    manager.loadFromFile();
                    displayAllBooks();
                    break;
                case 18:
                    System.out.println("\nThank you for using Library Management System!");
                    return;
                default:
                    System.out.println("✗ Invalid option! Please try again.");
            }
        }
    }
    
    private static void displayAllBooks() {
        if (manager.books.isEmpty()) {
            System.out.println("\n⚠ No books in the library.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(120));
        System.out.printf("| %-8s | %-30s | %-20s | %-15s | %-10s |\n", 
                         "ID", "TITLE", "AUTHOR", "GENRE", "STATUS");
        System.out.println("=".repeat(120));
        
        for (Book b : manager.books) {
            System.out.printf("| %-8d | %-30s | %-20s | %-15s | %-10s |\n",
                             b.id, 
                             truncate(b.title, 30), 
                             truncate(b.author, 20), 
                             truncate(b.genre, 15),
                             b.available ? "Available" : "Borrowed");
        }
        System.out.println("=".repeat(120));
        System.out.printf("Total Books: %d | Available: %d | Borrowed: %d\n", 
                         manager.getTotalBooks(), 
                         manager.getAvailableBooksCount(), 
                         manager.getBorrowedBooksCount());
    }
    
    private static void displayAvailableBooks() {
        ArrayList<Book> available = manager.getAvailableBooks();
        if (available.isEmpty()) {
            System.out.println("\n⚠ No available books.");
            return;
        }
        
        System.out.println("\n📚 AVAILABLE BOOKS:");
        System.out.println("=".repeat(100));
        System.out.printf("| %-8s | %-30s | %-20s | %-15s |\n", 
                         "ID", "TITLE", "AUTHOR", "GENRE");
        System.out.println("=".repeat(100));
        
        for (Book b : available) {
            System.out.printf("| %-8d | %-30s | %-20s | %-15s |\n",
                             b.id, 
                             truncate(b.title, 30), 
                             truncate(b.author, 20), 
                             truncate(b.genre, 15));
        }
        System.out.println("=".repeat(100));
        System.out.printf("Total Available: %d\n", available.size());
    }
    
    private static void displayBorrowedBooks() {
        ArrayList<Book> borrowed = manager.getBorrowedBooks();
        if (borrowed.isEmpty()) {
            System.out.println("\n⚠ No borrowed books.");
            return;
        }
        
        System.out.println("\n📖 BORROWED BOOKS:");
        System.out.println("=".repeat(100));
        System.out.printf("| %-8s | %-30s | %-20s | %-15s |\n", 
                         "ID", "TITLE", "AUTHOR", "GENRE");
        System.out.println("=".repeat(100));
        
        for (Book b : borrowed) {
            System.out.printf("| %-8d | %-30s | %-20s | %-15s |\n",
                             b.id, 
                             truncate(b.title, 30), 
                             truncate(b.author, 20), 
                             truncate(b.genre, 15));
        }
        System.out.println("=".repeat(100));
        System.out.printf("Total Borrowed: %d\n", borrowed.size());
    }
    
    private static void addBook(Scanner scanner) {
        System.out.println("\n--- ADD NEW BOOK ---");
        
        int id = readInt(scanner, "Enter Book ID: ");
        
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        if (!isValidText(title)) {
            System.out.println("✗ Invalid title!");
            return;
        }
        
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        if (!isValidText(author)) {
            System.out.println("✗ Invalid author name!");
            return;
        }
        
        System.out.print("Enter Genre (Fiction/Non-Fiction/Science/History/Other): ");
        String genre = scanner.nextLine();
        
        boolean added = manager.addBook(new Book(id, title, author, genre, true));
        
        if (added) {
            System.out.println("✓ Book added successfully!");
            displayAllBooks();
        } else {
            System.out.println("✗ Duplicate ID not allowed!");
        }
    }
    
    private static void deleteBook(Scanner scanner) {
        System.out.println("\n--- DELETE BOOK ---");
        int deleteId = readInt(scanner, "Enter Book ID to delete: ");
        
        Book book = manager.searchById(deleteId);
        if (book != null) {
            System.out.println("Book to delete: " + book.title);
            System.out.print("Confirm delete? (y/n): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                if (manager.deleteBook(deleteId)) {
                    System.out.println("✓ Book deleted successfully!");
                    displayAllBooks();
                } else {
                    System.out.println("✗ Failed to delete book!");
                }
            } else {
                System.out.println("ℹ Deletion cancelled.");
            }
        } else {
            System.out.println("✗ Book not found!");
        }
    }
    
    private static void searchById(Scanner scanner) {
        System.out.println("\n--- SEARCH BY ID ---");
        int searchId = readInt(scanner, "Enter Book ID: ");
        
        Book found = manager.searchById(searchId);
        
        if (found != null) {
            System.out.println("\n✓ Book Found:");
            System.out.println("-".repeat(60));
            System.out.printf("ID      : %d\n", found.id);
            System.out.printf("Title   : %s\n", found.title);
            System.out.printf("Author  : %s\n", found.author);
            System.out.printf("Genre   : %s\n", found.genre);
            System.out.printf("Status  : %s\n", found.available ? "Available" : "Borrowed");
            System.out.println("-".repeat(60));
        } else {
            System.out.println("✗ Book not found!");
        }
    }
    
    private static void searchByTitle(Scanner scanner) {
        System.out.println("\n--- SEARCH BY TITLE ---");
        System.out.print("Enter title keyword: ");
        String keyword = scanner.nextLine();
        
        ArrayList<Book> results = manager.searchByTitle(keyword);
        displaySearchResults(results, "title");
    }
    
    private static void searchByAuthor(Scanner scanner) {
        System.out.println("\n--- SEARCH BY AUTHOR ---");
        System.out.print("Enter author name: ");
        String keyword = scanner.nextLine();
        
        ArrayList<Book> results = manager.searchByAuthor(keyword);
        displaySearchResults(results, "author");
    }
    
    private static void searchByGenre(Scanner scanner) {
        System.out.println("\n--- SEARCH BY GENRE ---");
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();
        
        ArrayList<Book> results = manager.searchByGenre(genre);
        displaySearchResults(results, "genre");
    }
    
    private static void displaySearchResults(ArrayList<Book> results, String searchType) {
        if (results.isEmpty()) {
            System.out.println("✗ No books found matching the " + searchType + "!");
        } else {
            System.out.println("\n✓ Found " + results.size() + " book(s):");
            System.out.println("=".repeat(100));
            System.out.printf("| %-8s | %-30s | %-20s | %-15s | %-10s |\n", 
                             "ID", "TITLE", "AUTHOR", "GENRE", "STATUS");
            System.out.println("=".repeat(100));
            
            for (Book b : results) {
                System.out.printf("| %-8d | %-30s | %-20s | %-15s | %-10s |\n",
                                 b.id, 
                                 truncate(b.title, 30), 
                                 truncate(b.author, 20), 
                                 truncate(b.genre, 15),
                                 b.available ? "Available" : "Borrowed");
            }
            System.out.println("=".repeat(100));
        }
    }
    
    private static void borrowBook(Scanner scanner) {
        System.out.println("\n--- BORROW BOOK ---");
        int borrowId = readInt(scanner, "Enter Book ID to borrow: ");
        
        Book book = manager.searchById(borrowId);
        if (book == null) {
            System.out.println("✗ Book not found!");
        } else if (!book.available) {
            System.out.println("✗ Book is already borrowed!");
        } else {
            System.out.println("Book: " + book.title);
            System.out.print("Confirm borrow? (y/n): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                if (manager.borrowBook(borrowId)) {
                    System.out.println("✓ Book borrowed successfully!");
                    displayAllBooks();
                } else {
                    System.out.println("✗ Failed to borrow book!");
                }
            } else {
                System.out.println("ℹ Borrow cancelled.");
            }
        }
    }
    
    private static void returnBook(Scanner scanner) {
        System.out.println("\n--- RETURN BOOK ---");
        int returnId = readInt(scanner, "Enter Book ID to return: ");
        
        Book book = manager.searchById(returnId);
        if (book == null) {
            System.out.println("✗ Book not found!");
        } else if (book.available) {
            System.out.println("✗ Book is not borrowed!");
        } else {
            System.out.println("Book: " + book.title);
            System.out.print("Confirm return? (y/n): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                if (manager.returnBook(returnId)) {
                    System.out.println("✓ Book returned successfully!");
                    displayAllBooks();
                } else {
                    System.out.println("✗ Failed to return book!");
                }
            } else {
                System.out.println("ℹ Return cancelled.");
            }
        }
    }
    
    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("✗ Invalid integer! ");
            }
        }
    }
    
    private static boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty() && text.matches(".*[a-zA-Z].*");
    }
    
    private static String truncate(String str, int length) {
        if (str == null) return "";
        if (str.length() <= length) return str;
        return str.substring(0, length - 3) + "...";
    }
}