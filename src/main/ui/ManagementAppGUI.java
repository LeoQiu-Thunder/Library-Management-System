package ui;

import javax.swing.*;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;

import model.Book;
import model.Library;
import persistence.JsonReader;
import persistence.JsonWriter;

public class ManagementAppGUI {

    private JFrame frame;
    private Library library;
    private DefaultListModel<String> bookListModel;
    private JList<String> bookList;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/libraryManagement.json";

    // EFFECTS: initializes the library, and draws the graph.
    public ManagementAppGUI() {
        library = new Library();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        initialize();
    }

    // MODIFIES: this
    // EFFECTS: Initialize the GUI as normally shown, user interface components
    public void initialize() {
        this.frame = new JFrame();
        this.frame.setTitle("Library Management System");
        this.frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.frame.setSize(1000, 400);
        this.frame.setResizable(true);
        this.frame.setLayout(new BorderLayout());

        menuPanel();
        this.frame.setVisible(true);
    }

    // EFFECTS: Initialize Menu Panel for buttons
    private void menuPanel() {
        JPanel menuPanelA = new JPanel();
        menuPanelA.setLayout(new GridLayout(1, 6));

        // Adding buttons to the menuPanel as an example
        JButton addBookButton = new JButton("Add Book");
        JButton removeBookButton = new JButton("Remove Book");
        JButton viewBooksButton = new JButton("View Avaliable Books");
        JButton filterBooksButton = new JButton("Filter Books");
        JButton saveLibraryButton = new JButton("Save Library");
        JButton loadLibraryButton = new JButton("Load Library");

        menuPanelA.add(addBookButton);
        menuPanelA.add(removeBookButton);
        menuPanelA.add(viewBooksButton);
        menuPanelA.add(filterBooksButton);
        menuPanelA.add(saveLibraryButton);
        menuPanelA.add(loadLibraryButton);

        this.frame.add(menuPanelA, BorderLayout.NORTH);
        bookListPanel();
        addBookButton.addActionListener(e -> addBookAction());
        removeBookButton.addActionListener(e -> removeBookAction());
        viewBooksButton.addActionListener(e -> viewBooksAction());
        filterBooksButton.addActionListener(e -> filterBooksAction());
        saveLibraryButton.addActionListener(e -> saveLibraryAction());
        loadLibraryButton.addActionListener(e -> loadLibraryAction());
    }

    // EFFECTS: Display the Booklist Panel with Scroll bar
    private void bookListPanel() {
        bookListModel = new DefaultListModel<>();
        bookList = new JList<>(bookListModel);
        JScrollPane scrollPane = new JScrollPane(bookList);
        this.frame.add(scrollPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: adds a new book to the library based on user input and
    // updates the display
    private void addBookAction() {
        String title = JOptionPane.showInputDialog(this.frame, "Enter book title:");
        String author = JOptionPane.showInputDialog(this.frame, "Enter book author");
        String genre = JOptionPane.showInputDialog(this.frame, "Enter book genre");

        if (title != null && author != null && genre != null && !title.isEmpty() && !author.isEmpty()
                && !genre.isEmpty()) {
            Book book = new Book(title, author, genre, false);
            library.addBook(book);
            bookListModel
                    .addElement(book.getTitle() + " by " + book.getAuthor() + " type:" + " (" + book.getGenre() + ")");
        } else {
            JOptionPane.showMessageDialog(this.frame, "Invalid! Please enter valid book details.");
        }
    }

    // MODIFIES: this
    // EFFECTS: remove a book from library existing
    private void removeBookAction() {
        String title = JOptionPane.showInputDialog(this.frame, "Enter book title you want to remove:");
        if (title != null && !title.isEmpty()) {
            library.removeBook(title);
        } else {
            JOptionPane.showMessageDialog(this.frame, "Invalid! Please enter valid book title already in the library.");
        }
    }

    // MODIFIES: this
    // EFFECTS: displays all the available books in the library
    private void viewBooksAction() {
        bookListModel.clear();
        for (Book book : library.getAvailableBooks()) {
            bookListModel
                    .addElement(book.getTitle() + " by " + book.getAuthor() + " type:" + " (" + book.getGenre() + ")");
        }
    }

    // MODIFIES: this
    // EFFECTS: filters books based on genre and displays matching books
    private void filterBooksAction() {
        String genre = JOptionPane.showInputDialog(this.frame, "Enter genre to filter books:");
        if (genre != null && !genre.isEmpty()) {
            bookListModel.clear();
            for (Book book : library.getAvailableBooks()) {
                if (book.getGenre().equalsIgnoreCase(genre)) {
                    bookListModel.addElement(
                            book.getTitle() + " by " + book.getAuthor() + " type:" + " (" + book.getGenre() + ")");
                }
            }
        }
    }

    // EFFECTS: saves the current state of the library to a JSON file
    private void saveLibraryAction() {
        try {
            jsonWriter.open();
            jsonWriter.write(library);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this.frame, "Library saved successfully!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this.frame, "Unable to write into file: " + JSON_STORE);
        }
    }

    // EFFECTS: Loads the library state from a Json file and updates that library to
    // current library
    private void loadLibraryAction() {
        try {
            library = jsonReader.read();
            bookListModel.clear();
            for (Book book : library.getAvailableBooks()) {
                bookListModel.addElement(book.getTitle() + " by " + book.getAuthor() + " (" + book.getGenre() + ")");
            }
            JOptionPane.showMessageDialog(this.frame, "Library loaded successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this.frame, "Unable to read from file: " + JSON_STORE);
        }
    }
}
