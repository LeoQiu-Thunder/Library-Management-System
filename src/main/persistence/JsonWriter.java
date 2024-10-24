package persistence;

import java.io.FileNotFoundException;

import model.Library;

public class JsonWriter {

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter() {

    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file
    // cannot be opened for writing
    public void open() throws FileNotFoundException {

    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of library to file
    public void write(Library library) {

    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {

    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {

    }
}
