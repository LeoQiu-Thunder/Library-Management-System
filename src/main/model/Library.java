package model;
import static org.junit.jupiter.api.Assumptions.abort;

import java.util.ArrayList;

/*
 * Represents a collection of books in the library.
 * The library allows users to add books, view available books, search for books,
 * and manage book borrowing and returning.
 */
public class Library {
    private ArrayList<Book> books; // collection of books in the library

    /**
     * Constructs a new library with an empty collection of books.
     * 
     * REQUIRES: None
     * EFFECTS: initializes the library with an empty list of books.
     */
    public Library() {
        books = new ArrayList<>();
    }

    /**
     * Adds a new book to the library's collection.
     * 
     * MODIFIES: this
     * EFFECTS: the given book is added to the library's collection.
     */
    public void addBook(Book book) {
        this.books.add(book);
    }

     /**
     * Returns a list of books that are currently available (not borrowed).
     * 
     * EFFECTS: returns a list of books that are not currently borrowed.
     * 
     * return a list of available books
     */
    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> avaliableBooks = new ArrayList<>();
        for(Book book : books){
            if(!book.isBorrowed()){
                avaliableBooks.add(book);
            }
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
        for(Book book : books){
            if(book.getTitle().equals(title)){
                return book;
            }
        }
        return null;
    }

    /**
     * Borrows a book from the library by its title.
     * 
     * REQUIRES: title is a non-empty string
     * MODIFIES: the borrowed status of the book
     * EFFECTS: 
     * - marks the book with the given title as borrowed if available;
     * - returns true if the book was successfully borrowed, false if the book 
     *   is already borrowed or not found.
     */
    public boolean borrowBook(String title) {
        Book book = searchBookByTitle(title);
        if(book != null && !book.isBorrowed()){
            book.borrowBook();
            return true;
        }
        return false;
    }

    /**
     * Returns a book to the library by its title.
     * 
     * REQUIRES: title is a non-empty string
     * MODIFIES: the borrowed status of the book
     * EFFECTS: 
     * - marks the book with the given title as returned if it was borrowed;
     * - returns true if the book was successfully returned, false if the book 
     *   was not borrowed or not found.
     */
    public boolean returnBook(String title) {
        Book book = searchBookByTitle(title);
        if(book != null && book.isBorrowed()){
            book.returnBook();
            return true;
        }
        return false;
    }
}
