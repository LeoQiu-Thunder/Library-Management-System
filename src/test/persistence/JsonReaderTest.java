package persistence;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import model.Book;
import model.Library;

import java.io.IOException;
import java.util.List;

class JsonReaderTest extends JsonTest {
    
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Library library = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyLibrary() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyLibrary.json");
        try {
            Library library = reader.read();
            assertEquals(0, library.getAvailableBooks().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralLibrary() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralLibrary.json");
        try {
            Library library = reader.read();
            List<Book> books = library.getBooks();
            assertEquals(2, books.size());
            checkBook("1984", "George Orwell", "Dystopian",false, books.get(0));
            checkBook("To Kill a Mockingbird", "Harper Lee", "Fiction",false, books.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
