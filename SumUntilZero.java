import java.util.Scanner;
public class SumUntilZero {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        int sum=0;

        System.out.print("Enter a number (0 to stop):");
        int n=scanner.nextInt();

        while(n!=0){
            sum+=n;
            System.out.print("Enter a number (0 to stop):");
            n=scanner.nextInt();
        }
        System.out.println("The sum is: " + sum);
        scanner.close();
    }
    
}
