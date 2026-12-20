
package StudentRecordManagementSerialization;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op;

        try {

            FileHandler5 obj = new FileHandler5();

            // Loads existing records when program starts
            obj.loadData();

            while (true) {

                System.out.println(
                        "1) Add Record\n" +
                                "2) View Record\n" +
                                "3) Delete Record\n" +
                                "4) Update Record\n" +
                                "5) Exit"
                );

                System.out.println("Enter option:");
                op = sc.nextInt();

                if (op == 1) {
                    obj.addRecord();
                }
                else if (op == 2) {
                    obj.readData();
                }
                else if (op == 3) {
                    obj.deletRecord();
                }
                else if (op == 4) {
                    obj.updateRecord();
                }
                else if (op == 5) {

                    // Saves records before exiting
                    obj.saveRecord();

                    System.out.println("Data saved. Program exited.");
                    break;
                }
                else {
                    System.out.println("Invalid option");
                }
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
