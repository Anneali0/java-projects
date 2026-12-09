public class Employee { 
    private double salary; 
 
    public void setSalary(double salary) { 
        if (salary > 0) { 
            this.salary = salary; 
        } else { 
            System.out.println("Salary must be positive."); 
        } 
    } 
 
    public double getSalary() { 
        return salary; 
    } 
 
    public static void main(String[] args) { 
        Employee emp = new Employee(); 
        emp.setSalary(-500); 
        emp.setSalary(2500.0); 
        System.out.println("Salary: " + emp.getSalary()); 
    } 
}