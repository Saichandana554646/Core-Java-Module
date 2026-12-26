package Loops;

public class Palindrome {
    public static void main(String[] args){
        int n = 121;
        int palindrome = n;
        int reversed = 0;
        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        if (palindrome == reversed) {
            System.out.println(palindrome + " is a palindrome.");
        } else {
            System.out.println(palindrome + " is not a palindrome.");
        }
    }
}
