public class Leap {
    public static void main(String[] args){
        int year = 2012;
        if(year % 4 ==0 && year % 100 != 0 || (year % 400 == 0)){
            System.out.println("This is a leap year");
        }
        else{
            System.out.println("It is not a leap year");
        }
    }
}
