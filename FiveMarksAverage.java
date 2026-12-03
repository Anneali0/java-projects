import java.util.Scanner;

public class FiveMarksAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0.0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark " + i + ": ");
            double mark = scanner.nextDouble();
            total += mark;
        }

        double average = total / 5.0;
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        scanner.close();
    }
}
