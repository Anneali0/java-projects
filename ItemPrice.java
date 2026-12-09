import java.util.Scanner;
public class ItemPrice {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        double price;
        double total=0.0;

        do { 
            System.out.print("Enter price: ");
            price = scanner.nextDouble();

            if(price!=-1){
                total+=price;
            }

            
        } while (price!=-1);

        System.out.println("total price: "+total);
        scanner.close();
    }
    
}
