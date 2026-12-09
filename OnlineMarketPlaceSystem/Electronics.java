package OnlineMarketPlaceSystem;

public class Electronics extends Product{
    private double discount;

public Electronics(String productName,double price,int quantity,double discount){
    super(productName,price,quantity);
    this.discount=discount;

}
public void display(){
    System.out.println("product Name: "+this.productName);
    System.out.println("Price: "+this.price);
    System.out.println("discount: "+this.discount);
    System.out.println("Quantity: "+this.quantity);
    System.out.println("final Price: "+this.finalPrice());
    System.out.println("final Price of all: "+this.finalwithQuantity());
}
public double finalPrice(){
     discount=this.price*0.10;

    return this.price-discount;
}
    @Override
    public double finalwithQuantity(){
        return this.finalPrice()*this.quantity;
    }




}
