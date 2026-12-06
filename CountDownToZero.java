import java.util.Scanner;

public class CountDownToZero {
    public static void main(String[]args){

    Scanner scanner=new Scanner(System.in);
    System.out.print("Enter a positive number:");
    int n =scanner.nextInt();

    while (n>=0){
        System.out.println(n);
        n--;
    }
    scanner.close();
    } 
}
