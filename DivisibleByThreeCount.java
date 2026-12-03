public class DivisibleByThreeCount {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0) {
                count++;
            }
        }
        System.out.println("Count of numbers from 1 to 50 divisible by 3: " + count);
    }
}
