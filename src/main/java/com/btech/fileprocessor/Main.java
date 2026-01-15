package com.btech.fileprocessor;

public class Main {

    public static void main(String[] args) {
        System.out.println("Java File Data Processor Started");

        FileProcessor processor = new FileProcessor();
        processor.processFile("C:/Users/Rounak/Desktop/java-file-data-processor/input-files/data.txt");


        System.out.println("Processing Completed");
    }
}
