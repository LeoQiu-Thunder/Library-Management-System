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
        this.frame.setVisible(true);
    }


    // EFFECTS: Initialize Menu Panel for buttons
    public void MenuPanel() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(1, 5));

        // Adding buttons to the menuPanel as an example
        JButton addBookButton = new JButton("Add Book");
        JButton viewBooksButton = new JButton("View Avaliable Books");
        JButton filterBooksButton = new JButton("Filter Books");
        JButton saveLibraryButton = new JButton("Save Library");
        JButton loadLibraryButton = new JButton("Load Library");

        menuPanel.add(addBookButton);
        menuPanel.add(viewBooksButton);
        menuPanel.add(filterBooksButton);
        menuPanel.add(saveLibraryButton);
        menuPanel.add(loadLibraryButton);

        this.frame.add(menuPanel, BorderLayout.NORTH);
    }
}
