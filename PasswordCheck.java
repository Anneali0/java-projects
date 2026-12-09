import java.util.Scanner; 
 
public class PasswordCheck { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        String password = ""; 
 
        while (!password.equals("Java123")) { 
            System.out.print("Enter password: "); 
            password = scanner.next(); 
            if (!password.equals("Java123")) { 
                System.out.println("Wrong password. Try again."); 
            } 
        } 
 
        System.out.println("Password accepted!"); 
        scanner.close(); 
    } 
} 