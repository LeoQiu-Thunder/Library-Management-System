package persistence;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import model.Book;

public class JsonTest {
    protected void checkBook(String title, String author, String genre, boolean isBorrowed, Book book) {
        assertEquals(title, book.getTitle());
        assertEquals(author, book.getAuthor());
        assertEquals(genre, book.getGenre());
        assertFalse(isBorrowed);
    }
}
