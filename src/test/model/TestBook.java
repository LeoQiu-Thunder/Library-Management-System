package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestBook {

    private Book book;

    @BeforeEach
    public void runBefore() {
        book = new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", false);
    }

    @Test
    public void testConstructor() {
        assertEquals("The Great Gatsby", book.getTitle());
        assertEquals("F. Scott Fitzgerald", book.getAuthor());
        assertEquals("Fiction", book.getGenre());
        assertFalse(book.isBorrowed());
    }

    @Test
    public void testBorrowBook() {
        book.borrowBook();
        assertTrue(book.isBorrowed());
    }

    @Test
    public void testReturnBook() {
        book.borrowBook();
        book.returnBook();
        assertFalse(book.isBorrowed());
    }

    @Test
    public void testBorrowAndReturnSequence() {
        book.borrowBook();
        assertTrue(book.isBorrowed());
        book.returnBook();
        assertFalse(book.isBorrowed());
    }
}

