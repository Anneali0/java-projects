public class Car {
    String brand; 
    String model; 
    int year; 
 
    public void displayDetails() { 
        System.out.println("Brand: " + brand + ", Model: " + model + ", Year: " + year); 
    } 
 
    public static void main(String[] args) { 
        Car car1 = new Car(); 
        car1.brand = "Toyota"; 
        car1.model = "Camry"; 
        car1.year = 2023; 
 
        Car car2 = new Car(); 
        car2.brand = "Hyundai"; 
        car2.model = "Elantra"; 
        car2.year = 2024; 
 
        car1.displayDetails(); 
        car2.displayDetails(); 
    } 
}

