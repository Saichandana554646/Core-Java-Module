package Loops;

public class PrimeorNot {
    public static void main(String[] args){
        //Check whether a number is Prime or not
        int n = 7;
        int count = 0;
        for(int i =1; i <= n; i++){
            if(n % i == 0){
                count++;
            }
        }
        if(count == 2){
            System.out.println("Prime number");
        }
    }
}

