
package StudentRecordManagementSerialization;

import java.io.Serializable;
import java.util.Scanner;

public class Student implements Serializable {

    private int stdID;
    private String stdName;
    private double stdGPA;

    // Parameterized constructor
    public Student(int id, String name, double gpa) {
        this.stdID = id;
        this.stdName = name;
        this.stdGPA = gpa;
    }

    // Default constructor
    public Student() {
    }

    // Takes student information from the user
    public void inputData() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter ID:");
        this.setStdID(sc.nextInt());

        System.out.println("Enter Name:");
        sc.nextLine();
        this.setStdName(sc.nextLine());

        System.out.println("Enter GPA:");
        this.setStdGPA(sc.nextDouble());
    }

    // Getter and setter methods
    public int getStdID() {
        return stdID;
    }

    public void setStdID(int stdID) {
        this.stdID = stdID;
    }

    public String getStdName() {
        return stdName;
    }

    public void setStdName(String stdName) {
        this.stdName = stdName;
    }

    public double getStdGPA() {
        return stdGPA;
    }

    public void setStdGPA(double stdGPA) {
        this.stdGPA = stdGPA;
    }

    // Displays student information
    @Override
    public String toString() {
        return String.format(
                "ID: " + this.stdID +
                        "\nName: " + this.stdName +
                        "\nGPA: " + this.stdGPA
        );
    }
}
