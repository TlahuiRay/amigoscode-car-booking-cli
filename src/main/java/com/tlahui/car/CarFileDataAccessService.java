package com.tlahui.car;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CarFileDataAccessService implements ICarDAO{

    @Override
    public List<Car> getCars() {
        List<Car> carsSeedData = new ArrayList<>();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("cars.csv")) {
            if (inputStream == null) {
                throw new IllegalStateException("cars.csv file not found");
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8));


            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",", 5);

                UUID id = UUID.fromString(values[0].trim());
                String regNumber = values[1].trim();
                double price = Double.parseDouble(values[2].trim());
                Brand brand = switch (values[3].trim()) {
                    case "FORD" -> Brand.FORD;
                    case "CHEVROLET" -> Brand.CHEVROLET;
                    case "VOLKSWAGEN" -> Brand.VOLKSWAGEN;
                    case "TOYOTA" -> Brand.TOYOTA;
                    case "BYD" -> Brand.BYD;
                    default -> Brand.UNKNOWN;
                };
                boolean isElectric = Boolean.parseBoolean(values[4].trim());

                carsSeedData.add(new Car(id, regNumber, price, brand, isElectric));
            }
            return carsSeedData;

        } catch (IOException e) {
            throw new RuntimeException("Error reading cars from file.", e);
        }
    }
}
