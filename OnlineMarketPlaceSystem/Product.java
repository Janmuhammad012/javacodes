package OnlineMarketPlaceSystem;

public abstract class Product {
    protected String  productName;
    protected double price;
    protected   int quantity;

public abstract void display();
public abstract double finalPrice();
public abstract  double finalwithQuantity();

    public Product(String name,double price,int quantity){
        this.productName=name;
        this.price=price;
        this.quantity=quantity;
    }


}
