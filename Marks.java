public class Marks {
    public class MarksPassFail { 
    public static void main(String[] args) { 
        int[] marks = {80, 48, 65, 50, 32}; 
        int sum = 0; 
 
        for (int mark : marks) { 
            sum += mark; 
            if (mark >= 50) { 
                System.out.println(mark + ": Pass"); 
            } else { 
                System.out.println(mark + ": Fail"); 
            } 
        } 
 
        double average = (double) sum / marks.length; 
        System.out.println("Average: " + average); 
    } 
} 
    
    
}
