package FileHandlingBasic;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FileHandler fh = new FileHandler();

        // Create a student, fill it from the keyboard, save it
        Student std = new Student();
        std.inputData(sc);
        fh.writeData(std);

        // Show everything saved so far
        System.out.println("\n--- Saved students (id,name,gpa) ---");
        fh.readData();

        sc.close();
    }
}