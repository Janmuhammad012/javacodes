package SmartElectronicsStoreHierarchyMultilevelInheritance;

public class ElectronicProduct extends Product {

    protected int warrantyYears;
    protected double warrantyCostPerYear;

    public ElectronicProduct(int productId, String brand, double basePrice,
                             int warrantyYears, double warrantyCostPerYear) {
        super(productId, brand, basePrice); // must be the first line
        this.warrantyYears = warrantyYears;
        this.warrantyCostPerYear = warrantyCostPerYear;
    }

    // Base price + total warranty cost
    @Override
    public double calculateFinalPrice() {
        return super.calculateFinalPrice() + (warrantyYears * warrantyCostPerYear);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Warranty   : " + warrantyYears + " year(s)");
        System.out.printf("Warranty cost per year: %,.2f%n", warrantyCostPerYear);
    }
}