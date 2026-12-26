public class Count{
    public static void main(String[] args) {
        
        int a = 12345;
        int count = 0;

        while(a>0){
            int rem = a%10;
            a = a/10;
            count++;
        }
        System.out.println(count);

    }
}