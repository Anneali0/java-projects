import java.util.Scanner;

public class NumberGuessing {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int secret=19;
        int guess;
        

        do { 
            System.out.print("Enter your guess: ");
            guess=scanner.nextInt();

            if(guess>secret){
                System.out.println("Too high");
            }else if (guess<secret){
                System.out.println("Too low");
            }else {
                System.out.println("Correct!, you guessed the secret number");
            }

            
        } while (guess!=secret);
        scanner.close();
        
    }
    
}
