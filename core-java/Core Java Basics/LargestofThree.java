public class LargestofThree {
    public static void main(String[] args){
        int a = 28, b = 45, c = 55;
        if(a>b && a>c){
            System.out.println("a is greater");
        }
        else if(b>a && b>c){
            System.out.println("b is greater");
        }
        else{
            System.out.println("c is greater");
        }
    }
}
