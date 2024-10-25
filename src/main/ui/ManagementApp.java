package ui;

import model.Book;
import model.Library;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

// Library management Application
public class ManagementApp {

    private static final String JSON_STORE = "./data/libraryManagement.json";
    private Library library;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: initializes the library and scanner, and runs the application.
    public ManagementApp() throws FileNotFoundException {
        library = new Library();
        input = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        run();
    }

    /**
     * Runs the library management system.
     * 
     * EFFECTS: runs the console-based library management system, continuously
     * prompting
     * the user to select actions until they choose to quit.
     */
    public void run() {
        boolean keepRunning = true; // Quit app boolean variable
        String key = null;

        while (keepRunning) {
            displayAppMenu();
            key = input.next();
            input.nextLine();
            key = key.toLowerCase();

            if (key.equals("q")) {
                keepRunning = false;
            } else {
                System.out.println();
                processCommand(key);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String key) {
        if (key.equals("a")) {
            addBook();
        } else if (key.equals("v")) {
            viewAvailableBooks();
        } else if (key.equals("b")) {
            borrowBook();
        } else if (key.equals("r")) {
            returnBook();
        } else if (key.equals("s")) {
            searchBook();
        } else if (key.equals("save")) {
            saveLibrary();
        } else if (key.equals("load")) {
            loadLibrary();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    /**
     * Displays the menu of options to the user.
     * 
     * EFFECTS: prints a menu of actions that the user can select.
     */
    private void displayAppMenu() {
        System.out.println("\nLibrary Management System Control Keywords:");
        System.out.println("a - Add a new book");
        System.out.println("v - View available books");
        System.out.println("b - Borrow a book");
        System.out.println("r - Return a book");
        System.out.println("s - Search for a book");
        System.out.println("save - save your books in library to file");
        System.out.println("load - load your books in library to file");
        System.out.println("q - Quit");
    }

    /**
     * Prompts the user to add a new book to the library.
     * 
     * REQUIRES: the user inputs non-empty strings for title, author, and genre.
     * MODIFIES: this
     * EFFECTS: adds a new book to the library based on user input and prints a
     * success message.
     */
    private void addBook() {
        System.out.print("Enter book title: ");
        String title = input.nextLine();
        System.out.print("Enter book author: ");
        String author = input.nextLine();
        System.out.print("Enter book genre: ");
        String genre = input.nextLine();

        Book newBook = new Book(title, author, genre, false);
        library.addBook(newBook);
        System.out.println("Book added successfully.");
    }

    /**
     * Displays the list of available (not borrowed) books.
     * 
     * EFFECTS: prints the titles, authors, and genres of available books in the
     * library.
     */
    private void viewAvailableBooks() {
        System.out.println("Available books:");
        for (int i = 0; i < library.getAvailableBooks().size(); i++) {
            Book book = library.getAvailableBooks().get(i);
            System.out.println(book.getTitle() + " by " + book.getAuthor() + " type:" + " (" + book.getGenre() + ")");
        }
    }

    /**
     * Prompts the user to borrow a book by title.
     * 
     * REQUIRES: the user inputs a non-empty string for the book title.
     * MODIFIES: this
     * EFFECTS: marks the specified book as borrowed if available, prints success or
     * failure message.
     */
    private void borrowBook() {
        System.out.println("Please enter the title of the book you want to borrow: ");
        String title = input.nextLine();
        Book book = library.searchBookByTitle(title);

        if (library.borrowBook(title)) {
            System.out.println("You are successfully borrowed the \"" + title + "\" book.");
        } else if (book != null && !library.borrowBook(title)) {
            System.out.println("We have that book but it's already been borrowed.");
        } else {
            System.out.println("The book was not avaliable in the library right now.");
        }
    }

    /**
     * Prompts the user to return a book by title.
     * 
     * REQUIRES: the user inputs a non-empty string for the book title.
     * MODIFIES: this
     * EFFECTS: marks the specified book as returned if it was borrowed, prints
     * success or failure message.
     */
    private void returnBook() {
        System.out.println("Enter the title of the book you want to return: ");
        String title = input.nextLine();
        Book book = library.searchBookByTitle(title);
        if (library.returnBook(title)) {
            System.out.println("You have successfully returned \"" + title + "\" book.");
        } else if (book != null && !library.returnBook(title)) {
            System.out.println("We have that book at library and don't need to return.");
        } else {
            System.out.println("The book was not avaliable in the library right now.");
        }
    }

    /**
     * Prompts the user to search for a book by title, author, or genre.
     * 
     * REQUIRES: the user inputs a non-empty string for the search query.
     * MODIFIES: this
     * EFFECTS: searches for the book by title, author, or genre based on user's
     * choice
     * and prints the details of the matching books if found, otherwise prints a
     * "not found" message.
     */
    private void searchBook() {
        String searchType = searchMenu();

        if (searchType == null) {
            System.out.println();
            System.out.println("Invalid selection. Please choose a valid option.");
            return;
        }

        System.out.print("Enter your search query (Case-sensitive): ");
        String query = input.nextLine();

        boolean found = performSearch(searchType, query);

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    /**
     * Performs the actual search based on the search type.
     * 
     * REQUIRES: searchType is either "title", "author", or "genre"; query is
     * non-empty.
     * EFFECTS: returns true if matching books are found based on the search type
     * and query.
     * Prints the details of matching books.
     */
    private boolean performSearch(String searchType, String query) {
        boolean found = false;

        for (Book book : library.getAvailableBooks()) {
            if (searchCriteriamatch(book, searchType, query)) {
                System.out.println(
                        "Found: " + book.getTitle() + " by " + book.getAuthor() + " (Genre: " + book.getGenre() + ")");
                found = true;
            }
        }

        return found;
    }

    /**
     * Checks if a book matches the search criteria.
     * 
     * REQUIRES: searchType is either "title", "author", or "genre"; query is
     * non-empty.
     * EFFECTS: returns true if the book matches the search criteria based on the
     * search type.
     */
    private boolean searchCriteriamatch(Book book, String searchType, String query) {
        switch (searchType) {
            case "title":
                return book.getTitle().equals(query);
            case "author":
                return book.getAuthor().equals(query);
            case "genre":
                return book.getGenre().equals(query);
            default:
                return false;
        }
    }

    /**
     * Displays a menu for the user to select search criteria (title, author,
     * genre).
     * 
     * EFFECTS: displays the search menu and returns the user's choice ("title",
     * "author", or "genre").
     * If the user makes an invalid choice, returns null.
     */
    private String searchMenu() {
        System.out.println("Search by:");
        System.out.println("1 - Title");
        System.out.println("2 - Author");
        System.out.println("3 - Genre");
        System.out.print("Enter your choice (1/2/3): ");

        String choice = input.nextLine();

        switch (choice) {
            case "1":
                return "title";
            case "2":
                return "author";
            case "3":
                return "genre";
            default:
                return null;
        }
    }

    // EFFECTS: saves the library to file
    private void saveLibrary() {
        try {
            jsonWriter.open();
            jsonWriter.write(library);
            jsonWriter.close();
            System.out.println("Saved Books in Library from" + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file:" + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads library from file
    private void loadLibrary() {
        try {
            library = jsonReader.read();
            System.out.println("Loaded Books in Library from from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
