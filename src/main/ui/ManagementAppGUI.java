package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

import model.Book;
import model.EventLog;
import model.Event;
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
    private Image backgroundImage;

    // EFFECTS: initializes the library, and draws the graph.
    public ManagementAppGUI() {
        library = new Library();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        initialize();
    }

    // MODIFIES: this
    // EFFECTS: Load the background image
    private void loadBackgroundImage() {
        ImageIcon originalIcon = new ImageIcon("resources/images/library.jpg");
        backgroundImage = originalIcon.getImage().getScaledInstance(1000, 600, Image.SCALE_SMOOTH);
    }

    // MODIFIES: this
    // EFFECTS: Initialize the GUI as normally shown, user interface components
    private void initialize() {
        // Set up the main frame
        this.frame = new JFrame();
        this.frame.setTitle("Library Management System");
        this.frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.frame.setSize(1000, 600);
        this.frame.setResizable(true);

        loadBackgroundImage();

        // Create the panel with a background image
        JPanel contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setOpaque(false);

        menuPanel(contentPanel);
        bookListPanel(contentPanel);
        loadBackgroundImage();

        this.frame.setContentPane(contentPanel);
        this.frame.setVisible(true);

        windowListen();
    }

    // Effects: Added windowClosingListener print event log
    private void windowListen() {
        this.frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog(EventLog.getInstance());
            }
        });
    }

    // Effects: Print the event log to the console after app is closing
    private void printEventLog(EventLog el) {
        System.out.println("\nApplication Event Log: ");
        for (Event next : el) {
            System.out.println(next.toString() + "\n");
        }
    }

    // EFFECTS: Initialize Menu Panel for buttons
    private void menuPanel(JPanel contentPanel) {
        JPanel menuPanelA = new JPanel();
        menuPanelA.setLayout(new GridLayout(1, 6));
        menuPanelA.setOpaque(false);

        ImageIcon bookIcon = new ImageIcon(
                new ImageIcon("resources/images/book.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
        ImageIcon saveIcon = new ImageIcon(
                new ImageIcon("resources/images/save.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
        ImageIcon loadIcon = new ImageIcon(
                new ImageIcon("resources/images/load.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));

        getLoadLibraryButton(contentPanel, menuPanelA, bookIcon, saveIcon, loadIcon);
    }

    // EFFECTS: Adding buttons to the menuPanel as an example
    private void getLoadLibraryButton(JPanel contentPanel, JPanel menuPanelA, ImageIcon bookIcon, ImageIcon saveIcon,
            ImageIcon loadIcon) {
        JButton addBookButton = new JButton("Add Book", bookIcon);
        JButton removeBookButton = new JButton("Remove Book", bookIcon);
        JButton viewBooksButton = new JButton("View Avaliable Books", bookIcon);
        JButton filterBooksButton = new JButton("Filter Books", bookIcon);
        JButton saveLibraryButton = new JButton("Save Library", saveIcon);
        JButton loadLibraryButton = new JButton("Load Library", loadIcon);

        menuPanelA.add(addBookButton);
        menuPanelA.add(removeBookButton);
        menuPanelA.add(viewBooksButton);
        menuPanelA.add(filterBooksButton);
        menuPanelA.add(saveLibraryButton);
        menuPanelA.add(loadLibraryButton);

        contentPanel.add(menuPanelA, BorderLayout.NORTH);

        addBookButton.addActionListener(e -> addBookAction());
        removeBookButton.addActionListener(e -> removeBookAction());
        viewBooksButton.addActionListener(e -> viewBooksAction());
        filterBooksButton.addActionListener(e -> filterBooksAction());
        saveLibraryButton.addActionListener(e -> saveLibraryAction());
        loadLibraryButton.addActionListener(e -> loadLibraryAction());
    }

    // EFFECTS: Display the Booklist Panel with Scroll bar
    private void bookListPanel(JPanel contentPanel) {
        bookListModel = new DefaultListModel<>();
        bookList = new JList<>(bookListModel);
        bookList.setFont(new Font("Arial", Font.PLAIN, 16));
        bookList.setOpaque(false);
        bookList.setBackground(new Color(0, 0, 0, 0));
        JScrollPane scrollPane = new JScrollPane(bookList);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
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
            JOptionPane.showMessageDialog(this.frame, "Book added successfully.");
        } else {
            JOptionPane.showMessageDialog(this.frame, "Invalid! Please enter valid book details.");
        }
    }

    // MODIFIES: this
    // EFFECTS: remove a book from library existing
    private void removeBookAction() {
        String title = JOptionPane.showInputDialog(this.frame, "Enter book title you want to remove:");
        if (title != null && !title.isEmpty() && library.searchBookByTitle(title) != null) {
            library.removeBook(title);
            JOptionPane.showMessageDialog(this.frame, "Book removed successfully.");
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

            ImageIcon saveGifIcon = new ImageIcon("resources/images/save_success.gif");
            JOptionPane.showMessageDialog(this.frame, "Library saved successfully!", "Save Successful",
                    JOptionPane.INFORMATION_MESSAGE, saveGifIcon);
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

            ImageIcon loadGifIcon = new ImageIcon(
                    "resources/images/load_success.gif");
            JOptionPane.showMessageDialog(this.frame, "Library loaded successfully.", "Load Successful",
                    JOptionPane.INFORMATION_MESSAGE, loadGifIcon);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this.frame, "Unable to read from file: " + JSON_STORE);
        }
    }
}
