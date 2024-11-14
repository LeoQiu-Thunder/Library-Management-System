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
        JPanel menuPanelA = new JPanel();
        JPanel menuPanelB = new JPanel();

        menuPanelA.setLayout(new GridLayout(1, 3));
        menuPanelB.setLayout(new GridLayout(1, 2));

        // Adding buttons to the menuPanel as an example
        JButton addBookButton = new JButton("Add Book");
        JButton viewBooksButton = new JButton("View Avaliable Books");
        JButton filterBooksButton = new JButton("Filter Books");
        JButton saveLibraryButton = new JButton("Save Library");
        JButton loadLibraryButton = new JButton("Load Library");

        menuPanelA.add(addBookButton);
        menuPanelA.add(viewBooksButton);
        menuPanelA.add(filterBooksButton);
        menuPanelB.add(saveLibraryButton);
        menuPanelB.add(loadLibraryButton);

        this.frame.add(menuPanelA, BorderLayout.NORTH);
        this.frame.add(menuPanelB, BorderLayout.SOUTH);
    }
}
