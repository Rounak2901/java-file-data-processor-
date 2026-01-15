package com.btech.fileprocessor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileProcessor {

    public void processFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line);
            }

        } catch (IOException e) {
            ErrorLogger.logError("File reading error: " + e.getMessage());
        }
    }

    private void processLine(String line) {
        try {
            String[] data = line.split(",");

            String name = data[0];
            String skill = data[1];
            int experience = Integer.parseInt(data[2]);

            System.out.println(
                "Name: " + name +
                ", Skill: " + skill +
                ", Experience: " + experience + " years"
            );

        } catch (Exception e) {
            ErrorLogger.logError("Invalid data format: " + line);
        }
    }
}
