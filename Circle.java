public class Circle { 
    private double radius; 
 
    public Circle(double radius) { 
        setRadius(radius); 
    } 
 
    public double getRadius() { 
        return radius; 
    } 
 
    public void setRadius(double radius) { 
        if (radius >= 0) { 
            this.radius = radius; 
        } else { 
            System.out.println("Negative radius is not allowed."); 
        } 
    } 
 
    public double calculateArea() { 
        return Math.PI * radius * radius; 
    } 
 
    public static void main(String[] args) { 
        Circle c1 = new Circle(4.0); 
        Circle c2 = new Circle(-2.5); 
        c2.setRadius(7.0); 
 
        System.out.println("Area of c1: " + c1.calculateArea()); 
        System.out.println("Area of c2: " + c2.calculateArea()); 
    } 
}