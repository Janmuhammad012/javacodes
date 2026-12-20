
package StudentRecordManagementSerialization;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler5 {

    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // Loads previously saved student records
    public void loadData() throws Exception {

        File f = new File("rec5.dat");

        if (f.exists()) {
            FileInputStream fis = new FileInputStream("rec5.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);

            this.students = (ArrayList<Student>) ois.readObject();

            ois.close();
            fis.close();
        }
    }

    // Displays all student records
    public void readData() {

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Adds a new student record
    public void addRecord() {

        Student std = new Student();
        std.inputData();

        this.students.add(std);

        System.out.println("Record Added");
    }

    // Saves all student records into a file
    public void saveRecord() throws Exception {

        FileOutputStream fos = new FileOutputStream("rec5.dat");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(students);

        oos.close();
        fos.close();
    }

    // Deletes a student record using ID
    public void deletRecord() {

        int id;
        int flag = -1;

        System.out.println("Enter ID to delete record:");
        id = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {

            if (this.students.get(i).getStdID() == id) {
                flag = i;
                break;
            }
        }

        if (flag == -1) {
            System.out.println("Record not found");
        } else {
            this.students.remove(flag);
            System.out.println("Record deleted");
        }
    }

    // Updates student name and GPA using ID
    public void updateRecord() {

        int id;
        int flag = -1;

        System.out.println("Enter the ID:");
        id = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {

            if (this.students.get(i).getStdID() == id) {
                flag = i;
                break;
            }
        }

        if (flag == -1) {
            System.out.println("No Record found");
        } else {

            System.out.println("Enter new name:");
            sc.nextLine();
            this.students.get(flag).setStdName(sc.nextLine());

            System.out.println("Enter the new GPA:");
            this.students.get(flag).setStdGPA(sc.nextDouble());

            System.out.println("Record updated");
        }
    }
}
