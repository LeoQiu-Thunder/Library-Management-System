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
        boolean keepRunning = true;
        while (keepRunning) {
            displayMenu();
            String command = input.nextLine();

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
    private void displayMenu() {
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
        String title = input.next();
        System.out.print("Enter book author: ");
        String author = input.next();
        System.out.print("Enter book genre: ");
        String genre = input.next();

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
            System.out.println(book.getTitle() + " by " + book.getAuthor() + " (" + book.getGenre() );
        }
    }


}
