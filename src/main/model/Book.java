package model;

import org.json.JSONObject;

import persistence.Writable;

/*
 * The Book class represents a book in the library.
 * It contains details about the book such as the title, author, genre,
 * and whether the book is currently borrowed.
 */
public class Book implements Writable{
    private String title;       // title of the book
    private String author;      // author of the book
    private String genre;       // genre of the book
    private boolean isBorrowed; // availability status of the book

    /**
     * Constructs a new book with the given title, author, and genre.
     * 
     * REQUIRES: title, author, and genre are non-empty strings
     * EFFECTS: the book's title, author, and genre are set to the given values;
     * the book's initial availability status is set to not borrowed.
     * 
     * @param title the title of the book
     * @param author the author of the book
     * @param genre the genre of the book
     */
    public Book(String title, String author, String genre, boolean isBorrowed) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isBorrowed = isBorrowed; // default: book is not borrowed
    }

    // getter
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    /**
     * Returns whether the book is currently borrowed.
     * 
     * @return true if the book is borrowed, false otherwise
     */
    public boolean isBorrowed() {
        return isBorrowed;
    }

    /**
     * Marks the book as borrowed.
     * 
     * MODIFIES: this
     * EFFECTS: sets the book's status to borrowed.
     */
    public void borrowBook() {
        this.isBorrowed = true;
    }

    /**
     * Marks the book as returned.
     * 
     * MODIFIES: this
     * EFFECTS: sets the book's status to not borrowed.
     */
    public void returnBook() {
        this.isBorrowed = false;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("title", title);
        json.put("author", author);
        json.put("genre", genre);
        json.put("isBorrowed", isBorrowed);
        return json;
    }
}
