package FileHandlingBasic;

import java.util.Scanner;

public class Student {

    private int studentId;
    private String name;
    private double gpa;

    public Student() {
    }

    public Student(int id, String name, double gpa) {
        this.studentId = id;
        this.name = name;
        this.gpa = gpa;
    }

    // Reads the data from the user (the Scanner comes from main)
    public void inputData(Scanner sc) {
        System.out.print("Enter id: ");
        this.studentId = sc.nextInt();
        sc.nextLine(); // clears the leftover Enter after nextInt()

        System.out.print("Enter name: ");
        this.name = sc.nextLine();

        System.out.print("Enter gpa: ");
        this.gpa = sc.nextDouble();
    }

    // Must be spelled toString (capital S) to override Object's method
    @Override
    public String toString() {
        return studentId + "," + name + "," + gpa;
    }
}