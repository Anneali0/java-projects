public class Book2{ 
    private String title; 
    private boolean available; 
 
    public Book2(String title) { 
        this.title = title; 
        this.available = true; 
    } 
 
    public String getTitle() { 
        return title; 
    } 
 
    public boolean isAvailable() { 
        return available; 
    } 
 
    public void borrowBook() { 
        if (available) { 
            available = false; 
            System.out.println("Borrowed: " + title); 
        } else { 
            System.out.println("Already borrowed: " + title); 
        } 
    } 
 
    public void returnBook() { 
        available = true; 
        System.out.println("Returned: " + title); 
    } 
} 
