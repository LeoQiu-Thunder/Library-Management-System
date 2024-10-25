package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Book;
import model.Library;

class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            Library library = new Library();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testWriterEmptyLibrary() {
        try {
            Library library = new Library();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyLibrary.json");
            writer.open();
            writer.write(library);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyLibrary.json");
            library = reader.read();
            assertEquals(0, library.getAvailableBooks().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWorkroom() {
        try {
            Library library = new Library();
            library.addBook(new Book("To Kill a Mockingbird", "Harper Lee", "Fiction", false));
            library.addBook(new Book("1984", "George Orwell", "Dystopian", false));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralLibrary.json");
            writer.open();
            writer.write(library);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralLibrary.json");
            library = reader.read();
            List<Book> books = library.getBooks();
            assertEquals(2, books.size());
            checkBook("To Kill a Mockingbird", "Harper Lee", "Fiction", false, books.get(0));
            checkBook("1984", "George Orwell", "Dystopian", false, books.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
