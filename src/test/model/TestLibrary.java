package model;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestLibrary {
    private Library library;
    private Book book1;
    private Book book2;
    private Book book3;

    @BeforeEach
    void runBefore() {
        library = new Library();
        book1 = new Book("1984", "George Orwell", "Dystopian", false);
        book2 = new Book("To Kill a Mockingbird", "Harper Lee", "Fiction", false);
        book3 = new Book("Moby-Dick", "Herman Melville", "Adventure", false);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
    }

    @Test
    void testConstructor() {
        library = new Library();
        assertEquals(0, library.getAvailableBooks().size());
    }

    @Test
    void testAddBook() {
        assertEquals(3, library.getAvailableBooks().size());
    }

    @Test
    void testGetAvailableBooks() {
        List<Book> avaliableBooks = library.getAvailableBooks();
        assertEquals(3, avaliableBooks.size());
        assertTrue(avaliableBooks.contains(book1));
        assertTrue(avaliableBooks.contains(book2));
        assertTrue(avaliableBooks.contains(book3));

        library.borrowBook("1984");
        avaliableBooks = library.getAvailableBooks();
        assertEquals(2, avaliableBooks.size());
        assertFalse(avaliableBooks.contains(book1));
        assertTrue(avaliableBooks.contains(book2));
        assertTrue(avaliableBooks.contains(book3));
    }

    @Test
    void testSearchBookByTitle() {
        Book foundBook = library.searchBookByTitle("1984");
        assertEquals("1984", foundBook.getTitle());
        assertEquals(book1, foundBook);
        assertNotNull(foundBook);

        Book notFoundBook = library.searchBookByTitle("Harry Potter");
        assertNotEquals(book2, notFoundBook);
        assertNull(notFoundBook);
    }

    @Test
    void testBorrowBook() {
        assertTrue(library.borrowBook("1984"));
        assertFalse(library.borrowBook("1984"));
        assertFalse(library.borrowBook("Harry Potter"));
        assertTrue(book1.isBorrowed());
    }

    @Test
    void testReturnBook() {
        assertFalse(library.returnBook("1984"));
        assertTrue(library.borrowBook("1984"));
        assertTrue(book1.isBorrowed());

        assertTrue(library.returnBook("1984"));
        assertFalse(library.returnBook("Harry Potter"));

        assertFalse(book1.isBorrowed());
        assertFalse(library.returnBook("1984"));
    }

    @Test
    void testReturnAndBorrowBook() {
        assertTrue(library.borrowBook("To Kill a Mockingbird"));
        assertTrue(book2.isBorrowed());

        assertTrue(library.returnBook("To Kill a Mockingbird"));
        assertFalse(book2.isBorrowed());
    }

    @Test
    void testRemoveBook() {
        List<Book> avaliableBooks = library.getAvailableBooks();
        List<Book> books = library.getAvailableBooks();
        assertEquals(avaliableBooks, books);
        library.removeBook("1984");
        avaliableBooks = library.getAvailableBooks();
        books.remove(book1);
        assertEquals(avaliableBooks, books);
    }

    @Test
    void testRemoveBookDoNothing() {
        List<Book> avaliableBooks = library.getAvailableBooks();
        List<Book> books = library.getAvailableBooks();
        assertEquals(avaliableBooks, books);
        library.removeBook("14");
        avaliableBooks = library.getAvailableBooks();
        assertEquals(avaliableBooks, books);
        books.remove(book1);
        assertNotEquals(avaliableBooks, books);
    }
}
