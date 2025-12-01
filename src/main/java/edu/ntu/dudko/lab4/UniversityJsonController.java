package edu.ntu.dudko.lab4;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import edu.ntu.dudko.lab3.model.University;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class UniversityJsonController {

    private final Gson gson;

    public UniversityJsonController() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
    }

    public String convertUniversityToJson(University university) {
        return gson.toJson(university);
    }

    public University parseUniversityFromJson(String json) {
        return gson.fromJson(json, University.class);
    }

    public void writeUniversityToFile(University university, String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(university, writer);
        }
    }

    public University readUniversityFromFile(String filePath) throws IOException {
        try (FileReader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, University.class);
        }
    }
}
