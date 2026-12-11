package com.tlahui.user;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserFileDataAccessService implements IUserDAO{

    @Override
    public List<User> getUsers() {
        List<User> userSeedData = new ArrayList<>();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("users.csv")) {
            if (inputStream == null) {
                throw new IllegalStateException("users.csv file not found");
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8));

            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",",2);
                UUID id = UUID.fromString(values[0].trim());
                String name = values[1].trim();

                userSeedData.add(new User(id, name));
            }
            return userSeedData;

        } catch (IOException e) {
            throw new RuntimeException("Error reading users from file", e);
        }
    }
}
