package persistence;

import java.io.IOException;

import org.json.JSONObject;

import model.Library;

public class JsonReader {
    

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        
    }


    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Library read() throws IOException {
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return null;
    }

    // EFFECTS: parses Library from JSON object and returns it
    private Library parseLibrary(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: library
    // EFFECTS: parses books from JSON object and adds them to workroom
    private void addBooks(Library library, JSONObject jsonObject) {

    }

    // MODIFIES: library
    // EFFECTS: parses book from JSON object and adds it to workroom
    private void addBook(Library library, JSONObject jsonObject) {

    }
}
