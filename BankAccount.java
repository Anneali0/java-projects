public class BankAccount {
    String accountHolder; 
    double balance; 
 
    public void deposit(double amount) { 
        if (amount > 0) { 
            balance += amount; 
        } 
    } 
 
    public void displayBalance() { 
        System.out.println("Holder: " + accountHolder + " | Balance: " + balance); 
    } 
 
    public static void main(String[] args) { 
        BankAccount account = new BankAccount(); 
        account.accountHolder = "Layla"; 
        account.balance = 1000.0; 
 
        account.displayBalance(); 
        account.deposit(500.0); 
        account.displayBalance(); 
    } 
}
    

