public class NumdivBy3and5 {
    public static void main(String[] args){
        int a = 15;
        if(a % 3 == 0){
            if(a % 5 == 0){
                System.out.println("The number is divisible by Three and Five");
            }
        }
        else{
            System.out.println("The number is not divisible by Three and Five");
        }
    }
}
