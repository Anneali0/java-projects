public class LibrarySystem { 
    public static void main(String[] args) { 
        Book2[] books = { 
            new Book2("Java Fundamentals"), 
            new Book2("Database Systems"), 
            new Book2("Web Programming") 
        }; 
 
        System.out.println("Before borrowing:"); 
        for (Book2 b : books) { 
            System.out.println(b.getTitle() + " -> Available: " + b.isAvailable()); 
        } 
 
        books[0].borrowBook(); 
 
        System.out.println("After borrowing:"); 
        for (Book2 b : books) { 
            System.out.println(b.getTitle() + " -> Available: " + b.isAvailable()); 
        } 
    } 
} 
