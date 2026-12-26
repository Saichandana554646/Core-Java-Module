public class Grading {
    public static void main(String[] args) {
        int num = 85;
        if(num >=90){
            System.out.println("A+ grade");
        }
        else if(num >=80){
            System.out.println("A grade");
        }
        else if(num >= 70){
            System.out.println("B grade");
        }
        else if(num >= 60){
            System.out.println("C grade");
        }
        else if(num >= 50){
            System.out.println("D grade");
        }
        else{
            System.out.println("Fail");
        }
    }
}
