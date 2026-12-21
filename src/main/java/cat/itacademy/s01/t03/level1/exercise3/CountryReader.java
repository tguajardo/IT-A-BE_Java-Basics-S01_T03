package cat.itacademy.s01.t03.level1.exercise3;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class CountryReader {
    public static Map<String, String> loadCountries(Path filePath) {
        Map<String, String> countries = new HashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] lineParts = line.split(" ");
                if (lineParts.length == 2) {
                    countries.put(lineParts[0].replace("_", " ").trim(),
                            lineParts[1].replace("_", " ").trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading countries file: " + e.getMessage());
        }
        return countries;
    }
}
