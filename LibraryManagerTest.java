package com.library;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryManagerTest {

    @Test
    void testBorrowBook() {
        LibraryManager manager = new LibraryManager();
        manager.addBook(new Book(1, "Clean Code", "Robert Martin", "Science", true));
        assertTrue(manager.borrowBook(1));
        assertFalse(manager.searchById(1).available);
        assertFalse(manager.borrowBook(1));
    }

    @Test
    void testReturnBook() {
        LibraryManager manager = new LibraryManager();
        manager.addBook(new Book(2, "The Pragmatic Programmer", "Hunt & Thomas", "Science", false));
        assertTrue(manager.returnBook(2));
        assertTrue(manager.searchById(2).available);
        assertFalse(manager.returnBook(2));
    }

    @Test
    void testSearchByTitle() {
        LibraryManager manager = new LibraryManager();
        manager.addBook(new Book(3, "Introduction to Algorithms", "Cormen", "Science", true));
        manager.addBook(new Book(4, "Algorithms Unlocked", "Cormen", "Science", true));
        ArrayList<Book> results = manager.searchByTitle("algorithms");
        assertEquals(2, results.size());
        assertEquals(0, manager.searchByTitle("Harry Potter").size());
    }
}