import java.util.Scanner;
public class ValidMarkInput {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int mark;

        do { 
            System.out.print("Enter your mark: ");
            mark=scanner.nextInt();

            if(mark<0||mark>100){
                System.out.println("invalid mark, please enter a value between 1 and 100");
            }
            
        } while (mark<0||mark>100);

        System.out.println("valid mark recorded: "+mark);

        scanner.close();

        
    }
    
}
