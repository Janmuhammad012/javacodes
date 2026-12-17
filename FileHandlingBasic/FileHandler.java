package FileHandlingBasic;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {

    private String fileName = "students.txt";

    // Writes one student at the END of the file
    public void writeData(Student std) {
        // true = append mode: old records are kept
        // try (...) closes the file automatically
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(std.toString());
            bw.newLine(); // one student per line
            System.out.println("Record added.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    // Reads the file line by line and prints it
    public void readData() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("No records found yet.");
        }
    }
}