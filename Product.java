public class Product { 
    String name; 
    double price; 
 
    public Product(String name, double price) { 
        this.name = name; 
        this.price = price; 
    } 
 
    public static void main(String[] args) { 
        Product[] items = { 
            new Product("Pen", 1.5), 
            new Product("Notebook", 4.0), 
            new Product("Backpack", 29.99) 
        }; 
 
        for (Product item : items) { 
            System.out.println(item.name + " - $" + item.price); 
        } 
    } 
} 

