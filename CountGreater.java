public class CountGreater {
    public static void main(String[]args){
        int[]numbers={12,67,90,56,45};
        int count=0;

        for(int n:numbers){
            if(n>50){
                count++;
            }
        }
        System.out.println("count of values greater than 50: "+count);
    }
    
}
