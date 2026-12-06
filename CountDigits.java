import java.util.Scanner;
public class CountDigits {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter a positive integer:");
        int n=scanner.nextInt();
        int digits=0;

        while (n>0){
            n/=10;
            digits++;
        }
        System.out.println("number of digits: "+digits);
        scanner.close();
    }
    
}
