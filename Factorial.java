public class Factorial {
    public static void main(String[] args) {
        int number = 5;
        long factorial = 1;
        
        System.out.println("Calculating factorial of: " + number);
        
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        
        System.out.println("Factorial of " + number + " is: " + factorial);
    }
}
