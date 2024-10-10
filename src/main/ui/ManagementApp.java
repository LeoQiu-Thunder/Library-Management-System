package ui;

import model.Book;
import model.Library;

import java.util.Scanner;

// Library management Application
public class ManagementApp {

    private Library library;
    private Scanner input;

    // EFFECTS: initializes the library and scanner, and runs the application.
    public ManagementApp() {

        library = new Library();
        input = new Scanner(System.in);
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
        while (keepRunning) {
            displayAppMenu();
            String command = input.next();
            input.nextLine();
            System.out.println();

            switch (command.toLowerCase()) {
                case "a":
                    addBook();
                    break;
                case "v":
                    viewAvailableBooks();
                    break;
                case "b":
                    borrowBook();
                    break;
                case "r":
                    returnBook();
                    break;
                case "s":
                    searchBook();
                    break;
                case "q":
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Sorry that's an invalid command, please try again.");
            }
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

        Book newBook = new Book(title, author, genre);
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
     * Prompts the user to choose to search by title, author, or genre.
     * Then directs them to enter their search query accordingly.
     * 
     * EFFECTS: displays a menu for the user to choose search criteria
     * (title, author, or genre), and then searches for matching books.
     * If the user borrowed the book, that book will not in the finding list.
     */
    private void searchBook() {
        String searchType = searchMenu();

        if (searchType == null) {
            System.out.println();
            System.out.println("Invalid selection. Please choose a valid option.");
            searchBook();
        }

        System.out.print("Enter your search query (Please noticed the Upper and lower case for books): ");
        String query = input.nextLine();

        boolean found = false;

        for (int i = 0; i < library.getAvailableBooks().size(); i++) {
            Book book = library.getAvailableBooks().get(i);
            switch (searchType) {
                case "title":
                    if (book.getTitle().equals(query)) {
                        System.out.println(
                                "Found: " + book.getTitle() + " by " + book.getAuthor() + " type:" + " ("
                                        + book.getGenre() + ")");
                        found = true;
                    }
                    break;
                case "author":
                    if (book.getAuthor().equals(query)) {
                        System.out.println(
                                "Found: " + book.getTitle() + " by " + book.getAuthor() + " type:" + " ("
                                        + book.getGenre() + ")");
                        found = true;
                    }
                    break;
                case "genre":
                    if (book.getGenre().equals(query)) {
                        System.out.println(
                                "Found: " + book.getTitle() + " by " + book.getAuthor() + " type:" + " ("
                                        + book.getGenre() + ")");
                        found = true;
                    }
                    break;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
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
}
