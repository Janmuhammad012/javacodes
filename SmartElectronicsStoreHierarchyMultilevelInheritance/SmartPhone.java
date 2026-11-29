package SmartElectronicsStoreHierarchyMultilevelInheritance;

public class SmartPhone extends ElectronicProduct { // extends ElectronicProduct, not Product

    private int storageGB;
    private double fiveGModuleFee;

    public SmartPhone(int productId, String brand, double basePrice,
                      int warrantyYears, double warrantyCostPerYear,
                      int storageGB, double fiveGModuleFee) {
        super(productId, brand, basePrice, warrantyYears, warrantyCostPerYear);
        this.storageGB = storageGB;
        this.fiveGModuleFee = fiveGModuleFee;
    }

    // ElectronicProduct's price (base + warranty) + 5G fee
    @Override
    public double calculateFinalPrice() {
        return super.calculateFinalPrice() + fiveGModuleFee;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Storage    : " + storageGB + " GB");
        System.out.printf("5G module fee: %,.2f%n", fiveGModuleFee);
    }
}