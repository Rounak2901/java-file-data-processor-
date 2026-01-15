package com.btech.fileprocessor;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorLogger {

    public static void logError(String message) {
        try (FileWriter writer = new FileWriter("logs/error.log", true)) {
            writer.write(LocalDateTime.now() + " - " + message + "\n");
        } catch (IOException e) {
            System.out.println("Unable to write log file");
        }
    }
}
