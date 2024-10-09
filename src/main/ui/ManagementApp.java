package ui;

import model.Book;
import model.Library;

import java.util.Scanner;

// Library management Application
public class ManagementApp {

    private Library library;
    private Scanner input;
    
    //EFFECTS: initializes the library and scanner, and runs the application.
    public ManagementApp(){

        library = new Library();
        input = new Scanner(System.in);
        run();
    }

    /**
     * Runs the library management system.
     * 
     * EFFECTS: runs the console-based library management system, continuously prompting
     * the user to select actions until they choose to quit.
     */
    public void run() {
        boolean keepRunning = true;
        while (keepRunning) {
            displayMenu();
            String command = input.nextLine();

            switch (command.toLowerCase()) {
                case "1":
                    addBook();
                    break;
                case "2":
                    viewAvailableBooks();
                    break;
                case "3":
                    borrowBook();
                    break;
                case "4":
                    returnBook();
                    break;
                case "5":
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
}
