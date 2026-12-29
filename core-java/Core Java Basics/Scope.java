public class Scope 
{
    public static void main(String[] args) 
    {
        int a = 10;
        int b = 20;
        System.out.println(a + b);
        {
            a = 46;
            b = 80;
        }
        System.out.println(b);
    }
    
    static void random(int marks)
    {
        int num = 58;
        System.out.println(num);
        System.out.println(marks);
    }

}
