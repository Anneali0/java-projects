public class Book { 
    String title; 
    String author; 
    int pages; 
 
    public Book(String title, String author, int pages) { 
        this.title = title; 
        this.author = author; 
        this.pages = pages; 
    } 
 
    public void displayInfo() { 
        System.out.println("Title: " + title + ", Author: " + author + ", Pages: " + pages); 
    } 
 
    public static void main(String[] args) { 
        Book book1 = new Book("OOP in Java", "Mark Allen", 280); 
        Book book2 = new Book("Algorithms", "CLRS", 1312); 
 
        book1.displayInfo(); 
        book2.displayInfo(); 
    } 
}