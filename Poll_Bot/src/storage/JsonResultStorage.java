package storage;

import model.PollResult;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class JsonResultStorage implements ResultStorageService {
    private static final String FILE_PATH = "results.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    @Override
    public void save(PollResult result) {
        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            gson.toJson(result, writer);
            writer.write("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}