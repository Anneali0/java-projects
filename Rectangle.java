public class Rectangle { 
    double length; 
    double width; 
 
    public double calculateArea() { 
        return length * width; 
    } 
 
    public static void main(String[] args) { 
        Rectangle r = new Rectangle(); 
        r.length = 6.0; 
        r.width = 4.0; 
 
        System.out.println("Area: " + r.calculateArea()); 
    } 
} 