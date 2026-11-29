package SmartElectronicsStoreHierarchyMultilevelInheritance;

/**
 * Base class for all products in the store.
 * Static variables are shared by every product.
 */
public class Product {

    protected int productId;
    protected String brand;
    protected double basePrice;

    // Static: one copy for the whole store
    protected static int totalProducts = 0;
    protected static double totalSalesRevenue = 0.0;

    public Product(int productId, String brand, double basePrice) {
        this.productId = productId;
        this.brand = brand;
        this.basePrice = basePrice;
        totalProducts++; // counts every Product, ElectronicProduct and SmartPhone
    }

    // Child classes override this and add their own charges
    public double calculateFinalPrice() {
        return basePrice;
    }

    // Records a sale: uses the CHILD's final price (polymorphism)
    public void recordSale(int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity for product " + productId + ". Sale rejected.");
            return;
        }
        totalSalesRevenue += calculateFinalPrice() * quantity;
    }

    // Only prints. It must not change any data.
    public void displayDetails() {
        System.out.println("Product ID : " + productId);
        System.out.println("Brand      : " + brand);
        System.out.printf("Base price : %,.2f%n", basePrice);
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public static double getTotalSalesRevenue() {
        return totalSalesRevenue;
    }
}