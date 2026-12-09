package OnlineMarketPlaceSystem;

public class Test {
    public static void main(String[] args){
        Product[]products=new Product[3];
        products[0]=new Book("Physics",700,2,0.10);
        products[1]=new clothing("shaneel",3000,5,0.05);
        products[2]=new Electronics("Iron",2000,2,0.15);
        for(int i=0;i<products.length;i++){
            products[i].display();
            System.out.println("------------------------------");
        }

    }
}
