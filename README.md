# Java File Data Processor

A Java-based console application that processes structured text files, validates records, and logs errors without interrupting execution.  
This project demonstrates file handling, validation, and robust error handling in Java.

---

## Project Objective

The objective of this project is to automate structured file processing and reduce manual effort by reading, validating, and processing data files while safely handling invalid data.

---

## Features

- Reads structured data from a text file  
- Validates each record before processing  
- Processes only valid records  
- Logs invalid records without stopping execution  
- Demonstrates file I/O and exception handling in Java  
- Beginner-friendly and BTech-level project  

---

## Project Structure
java-file-data-processor/
│
├── src/
│ └── main/java/com/btech/fileprocessor/
│ ├── Main.java
│ ├── FileProcessor.java
│ └── ErrorLogger.java
│
├── input-files/
│ └── data.txt
│
├── logs/
│ └── error.log
│
└── README.md


---

## Input File Format

The application expects comma-separated values in the following format:
Name,Skill,Experience


### Valid Example
Ravi,Java,3
Anita,Python,2
Rahul,SQL,4


### Invalid Example (will be logged)
WrongDataOnlyOneField
Ravi,Java,3 years



---

## How the Program Works

1. Reads the input file line by line  
2. Splits each line using a comma  
3. Validates:
   - Exactly three fields  
   - Experience must be a number  
4. Prints valid records to the console  
5. Logs invalid records to `logs/error.log`  
6. Continues execution without crashing  

---

## How to Compile and Run

### Step 1: Navigate to the project folder
cd Desktop/java-file-data-processor


Step 2: Compile the source files
javac src/main/java/com/btech/fileprocessor/*.java

Step 3: Run the application
java -cp src/main/java com.btech.fileprocessor.Main



Sample Output
Java File Data Processor Started
Name: Ravi, Skill: Java, Experience: 3 years
Name: Anita, Skill: Python, Experience: 2 years
Name: Rahul, Skill: SQL, Experience: 4 years
Processing Completed


Error Logging

Invalid records are logged in:

logs/error.log


Example:

Invalid data format: WrongDataOnlyOneField


This ensures fault tolerance and reliable data processing.





Why .class Files Are Not Included

.class files are auto-generated during compilation

They depend on the Java version and system

They can be recreated anytime using javac

Best practice is to upload source code only

Therefore, only .java files are included in this repository.

Academic Relevance

This project is suitable for:

BTech Java / OOPS / File Handling labs

Mini-project submission

GitHub portfolio

Viva and interview discussion

Author

Rounak Dhall
BTech Student

Conclusion

The Java File Data Processor demonstrates efficient file handling, input validation, exception handling, and logging mechanisms, making it a reliable and real-world applicable Java project.
