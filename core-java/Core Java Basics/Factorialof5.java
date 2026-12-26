package Loops;

public class Factorialof5 {
    public static void main(String[] args) {
        int num = 5;
        long fact = 1;
        for(int i = 1; i <= num; i++) {
            fact *= i;
        }
        System.out.println("Factorial of 5 is: " +fact);
    }
}

