package ui;

import javax.swing.*;
import java.awt.*;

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
        Initialize();
    }

    // MODIFIES: this
    // EFFECTS: Initialize the GUI as normally shown, user interface components
    public void Initialize() {
        this.frame = new JFrame();
        this.frame.setTitle("Library Management System");
        this.frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.frame.setSize(800, 600);
        this.frame.setResizable(true);
        this.frame.setLayout(new BorderLayout());

        MenuPanel();
        // Prompt to load data startup
        promptLoadOnStart();

        // Prompt to save date before exit
        promptSaveWhenExit();

        this.frame.setVisible(true);
    }

    // EFFECTS: Initialize Menu Panel for buttons
    private void MenuPanel() {
        JPanel menuPanelA = new JPanel();
        menuPanelA.setLayout(new GridLayout(1, 5));

        // Adding buttons to the menuPanel as an example
        JButton addBookButton = new JButton("Add Book");
        JButton viewBooksButton = new JButton("View Avaliable Books");
        JButton filterBooksButton = new JButton("Filter Books");
        JButton saveLibraryButton = new JButton("Save Library");
        JButton loadLibraryButton = new JButton("Load Library");

        menuPanelA.add(addBookButton);
        menuPanelA.add(viewBooksButton);
        menuPanelA.add(filterBooksButton);
        menuPanelA.add(saveLibraryButton);
        menuPanelA.add(loadLibraryButton);

        this.frame.add(menuPanelA, BorderLayout.NORTH);
        BookListPanel();
        addBookButton.addActionListener(e -> addBookAction());
        viewBooksButton.addActionListener(e -> viewBooksAction());
        filterBooksButton.addActionListener(e -> filterBooksAction());
        saveLibraryButton.addActionListener(e -> saveLibraryAction());
        loadLibraryButton.addActionListener(e -> loadLibraryAction());
    }

    // EFFECTS: Display the Booklist Panel with Scroll bar
    private void BookListPanel() {
        bookListModel = new DefaultListModel<>();
        bookList = new JList<>(bookListModel);
        JScrollPane scrollPane = new JScrollPane(bookList);
        this.frame.add(scrollPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: prompts the useer to load library data at the start of the application
    private void promptLoadOnStart() {
        // Todo
    }

    // MODIFIES: this
    // EFFECTS: prompts the user to save library data before the application exits()
    private void promptSaveWhenExit() {
        // Todo
    }

    // MODIFIES: this
    // EFFECTS: adds a new book to the library based on user input and
    // updates the display
    private void addBookAction() {
        // Todo
    }

    // MODIFIES: this
    // EFFECTS: displays all the available books in the library
    private void viewBooksAction() {
        // TD
    }

    // MODIFIES: this
    // EFFECTS: filters books based on genre and displays matching books
    private void filterBooksAction() {

    }

    // EFFECTS: saves the current state of the library to a JSON file
    private void saveLibraryAction() {

    }

    // EFFECTS: Loads the library state from a Json file and updates that library to current library
    private void loadLibraryAction() {

    }
}
