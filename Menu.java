import java.util.Scanner;

public class Menu {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        int option;
        do{
            System.out.println("Enter choice:");
            System.out.println("1.ADD");
            System.out.println("2.SUBTRACT");
            System.out.println("3.MULTIPLY");
            System.out.println("4.EXIT");
            option=scanner.nextInt();
    
        }while(option!=4);

        System.out.println("Exiting...");
        scanner.close();
    }
    
}
