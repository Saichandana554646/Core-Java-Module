package Loops;

public class SPY {
    public static void main(String[] args){
        int n = 72;
        int sum = 0;
        int product = 1;
        while(n>0){
            int rem = n % 10;
            sum = sum + rem;
            product = product * rem;
            n = n / 10;
        
        }
        if(sum == product){
            System.out.println("SPY number");
        }
        else{
            System.out.println("Not a SPY number");
        }
    }
}
