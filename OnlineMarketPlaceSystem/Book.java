package OnlineMarketPlaceSystem;

public class Book extends Product{
    private double discount;

    public Book(String productName, double price, int quantity,double discount) {
        super(productName, price, quantity);
        this.discount=discount;

    }

    public void display(){
        System.out.println("Book Name: "+this.productName);
        System.out.println("Price: "+this.price);
        System.out.println("Quantity: "+this.quantity);
        System.out.println("discount: "+this.discount);
        System.out.println("final price: "+this.finalPrice());
        System.out.println("final Price of all: "+this.finalwithQuantity());
    }

    public double finalPrice(){
        this.discount=this.price*0.05;

        return this.price-discount;
    }
    @Override
    public double finalwithQuantity(){
        return this.finalPrice()*this.quantity;
    }


}
