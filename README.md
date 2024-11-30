# My Personal Project --- Library Management System

- The `Library Management System` will help users organize and manage their book collections. It allows users to add `new books`, `search for specific books by title or author`, and `track whether books are available or loaned out`. Users can borrow and return books, and the system will display a list of all books currently available in the library.

- This project can be useful for `librarians` or anyone `who manages a personal or small library`. It was interesting to me because it solves the real-world problem of `tracking books` and their `availability`. It also provides a great way for people who love reading or organizing books to practice coding and design useful tools.

## User adding

**X:** *Book*

**Y:** *Library*

## User Stories

- As a user, I want to add a book to the library's collection, including title, author, and genre.*(X and Y story)*
- As a user, I want to view a list of available books.*(User viewing a list of items)*
- As a user, I want to check out or return a book, marking its availability status.
- As a user, I want to search for books by title, author, or genre so that I can quickly find the book I am looking for.
- As a user, I want to be able to save my to-do list to file (if I so choose)
- As a user, I want to be able to choose to load my to-do list from the file so that I can continue from where I left last time.


# Running the Application
There are two versions of the Library Management System available for testing:

## Console-Based Version:
To run the console-based version of the Library Management System, use the following:
src/main/ui/Main.java

## Graphical User Interface (GUI) Version:
To run the GUI-based version of the Library Management System, use the following:
src/main/ui/MainGUI.java

## Instructions for End User
- You can generate the first required action related to the user story `"adding multiple books to the library"` by clicking on the `"Add Book"` button and entering the details of the book.
- You can generate the second required action related to the user story `"adding multiple books to the library"` by clicking on the `"Remove Book"` button and entering the title of the book you want to remove.
- You can locate my visual component by viewing the book list panel displayed in the center of the application window.
- You can save the state of my application by clicking on the `"Save Library"` button in the menu panel.
- You can reload the state of my application by clicking on the `"Load Library"` button in the menu panel.

## Phase 4: Task 2
- Application Event Log for console app:

Step 0: Book added: The Great Gatsby
Step 1: Book added: 1984
Step 2: Book added: To Kill a Mockingbird
Step 3: Book borrowed: 1984
Step 4: Check for available books
Step 5: Book returned: 1984
Step 6: Book borrowed: 1984
Step 7: Book borrowed: The Great Gatsby
Step 8: Book borrowed: To Kill a Mockingbird
Step 9: Check for available books
Library is empty now!


- Application Event Log for GUI:

Application Event Log: 
Step 0: Book added: 1984
Step 1: Book added: The Great Gatsby
Step 2: Book removed: 1984
Step 3: Check for avaliable books
Step 4: Book removed: The Great Gatsby
Step 5: Check for avaliable books
Library is empty now!
Step 6: Book added: 1984
Step 7: Check for avaliable books

## Phase 4: Task 3

Reflecting on the design presented in the UML class diagram, one potential area for improvement is the coupling between the `Library` class and other components, such as `JsonWriter`, `JsonReader`, and `EventLog`.
 Currently, `Library` handles a wide range of responsibilities, including managing books, processing borrowing and returning logic, and interacting with data persistence and logging.
This increases the coupling within the system and makes it harder to test or extend individual functionalities.
In general I should make more classes and distribute specific function for each of them.
If more time were available, one refactoring approach would be to apply the Single Responsibility Principle by extracting persistence-related logic (e.g., `toJson()` and related methods) into a dedicated persistence service.

