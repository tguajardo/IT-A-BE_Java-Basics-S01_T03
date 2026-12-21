package cat.itacademy.s01.t03.level1.exercise3;

import java.nio.file.Path;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Path filePath = Path.of(
                "src/main/resources/cat/itacademy/s01/t03/level1/exercise3/countries.txt"
        );

        Map<String, String> countries =
                CountryReader.loadCountries(filePath);

        countries.forEach((country, capital) ->
                System.out.println(country + " -> " + capital)
        );
    }
}
