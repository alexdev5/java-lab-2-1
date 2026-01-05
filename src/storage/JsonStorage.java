package storage;

import java.time.LocalDate;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import model.JournalRecord;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonStorage {

    private static final String FILE_NAME = "journal.json";

    private final Gson gson;
    private List<JournalRecord> records;

    public JsonStorage() {
        gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .setPrettyPrinting()
                .create();

        records = loadFromFile();
    }

    public void addRecord(JournalRecord record) {
        records.add(record);
        saveToFile();
    }

    public List<JournalRecord> getAllRecords() {
        return records;
    }

    // ===== JSON =====

    private void saveToFile() {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(records, writer);
        } catch (IOException e) {
            System.out.println("Помилка збереження у файл.");
        }
    }

    private List<JournalRecord> loadFromFile() {
        try (FileReader reader = new FileReader(FILE_NAME)) {
            Type type = new TypeToken<List<JournalRecord>>() {}.getType();
            return gson.fromJson(reader, type);
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}
