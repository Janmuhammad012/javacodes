package SmartElectronicsStoreHierarchyMultilevelInheritance;

public class Test {

    public static void main(String[] args) {

        // 1) Create objects of ElectronicProduct and SmartPhone
        ElectronicProduct tv = new ElectronicProduct(1, "Sony", 50000, 2, 200);
        SmartPhone phone1 = new SmartPhone(2, "Samsung", 90000, 2, 500, 128, 5000);
        SmartPhone phone2 = new SmartPhone(3, "Apple", 150000, 1, 1000, 256, 8000);

        // 2) Record customer sales
        tv.recordSale(3);
        phone1.recordSale(2);
        phone2.recordSale(1);
        phone2.recordSale(0); // invalid: rejected

        // 3) Display full details and final unit prices
        tv.displayDetails();
        System.out.printf("Final unit price: %,.2f%n%n", tv.calculateFinalPrice());

        phone1.displayDetails();
        System.out.printf("Final unit price: %,.2f%n%n", phone1.calculateFinalPrice());

        phone2.displayDetails();
        System.out.printf("Final unit price: %,.2f%n%n", phone2.calculateFinalPrice());

        // 4) Store statistics
        System.out.println("====== Store Summary ======");
        System.out.println("Total products     : " + Product.getTotalProducts());
        System.out.printf("Total sales revenue: %,.2f%n", Product.getTotalSalesRevenue());
    }
}
