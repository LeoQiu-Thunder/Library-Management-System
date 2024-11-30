package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/*
 * Represents a collection of books in the library.
 * The library allows users to add books, view available books, search for books,
 * and manage book borrowing and returning.
 */
public class Library implements Writable {
    private List<Book> books; // collection of books in the library
    private int step;

    /**
     * Constructs a new library with an empty collection of books.
     * 
     * REQUIRES: None
     * EFFECTS: initializes the library with an empty list of books.
     */
    public Library() {
        books = new ArrayList<>();
        step = 0;
    }

    /**
     * Adds a new book to the library's collection and logs the event.
     * 
     * MODIFIES: this
     * EFFECTS: the given book is added to the library's collection and logs the
     * event.
     */
    public void addBook(Book book) {
        this.books.add(book);
        EventLog.getInstance().logEvent(new Event("Step " + step++ + ": " + "Book added: " + book.getTitle()));
    }

    // EFFECTS: returns an unmodifiable list of books in this library
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    /**
     * Returns a list of books that are currently available (not borrowed).
     * 
     * EFFECTS: returns a list of books that are not currently borrowed.
     * 
     * return a list of available books
     */
    public List<Book> getAvailableBooks() {
        List<Book> avaliableBooks = new ArrayList<>();
        for (Book book : books) {
            if (!book.isBorrowed()) {
                avaliableBooks.add(book);
            }
        }
        EventLog.getInstance().logEvent(new Event("Step " + step++ + ": " + "Check for avaliable books"));
        if (avaliableBooks.isEmpty()) {
            EventLog.getInstance().logEvent(new Event("Library is empty now!"));
        }
        return avaliableBooks;
    }

    /**
     * Searches for a book by its title.
     * 
     * REQUIRES: title is a non-empty string
     * EFFECTS:
     * - returns the book with the given title if it exists;
     * - returns null if no such book is found.
     */
    public Book searchBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    /**
     * REQUIRES: title is a non-empty string
     * MODIFIES: the borrowed status of the book
     * EFFECTS:
     * - marks the book with the given title as borrowed if available and logs the
     * event;
     * - returns true if the book was successfully borrowed, false if the book
     * is already borrowed or not found.
     */
    public boolean borrowBook(String title) {
        Book book = searchBookByTitle(title);
        if (book != null && !book.isBorrowed()) {
            book.borrowBook();
            EventLog.getInstance().logEvent(new Event("Step " + step++ + ": " + "Book borrowed: " + book.getTitle()));
            return true;
        }
        return false;
    }

    /**
     * REQUIRES: title is a non-empty string
     * MODIFIES: the borrowed status of the book
     * EFFECTS:
     * - marks the book with the given title as returned if it was borrowed and logs
     * the event;
     * - returns true if the book was successfully returned, false if the book
     * was not borrowed or not found.
     */
    public boolean returnBook(String title) {
        Book book = searchBookByTitle(title);
        if (book != null && book.isBorrowed()) {
            book.returnBook();
            EventLog.getInstance().logEvent(new Event("Step " + step++ + ": " + "Book returned: " + book.getTitle()));
            return true;
        }
        return false;
    }

    /**
     * Removes the book with the given title from the library and logs the event.
     * 
     * MODIFIES: this
     * EFFECTS: remove the book with the given title, if no such book do nothing,
     * and logs the event.
     */
    public void removeBook(String title) {
        Book book = searchBookByTitle(title);
        if (book != null) {
            books.remove(book);
            EventLog.getInstance().logEvent(new Event("Step " + step++ + ": " + "Book removed: " + book.getTitle()));
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("books", booksToJson());
        return json;
    }

    // EFFECTS: returns books in this Library as a JSON array
    private JSONArray booksToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Book book : books) {
            jsonArray.put(book.toJson());
        }

        return jsonArray;
    }
}
