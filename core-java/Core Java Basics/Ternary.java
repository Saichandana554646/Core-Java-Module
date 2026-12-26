public class Ternary {
    public static void main(String[] args){
        int age = 25;
        String s = (age>=18) ? "Eligible" : "Not eligible";
        System.out.println(s);

        boolean b = (2>3) ? true : false;
        System.out.println(b);

        int a = 10;
        String str = (a % 10 == 0) ? "Multiple of 10" : "Not a multiple of 10";
        System.out.println(str);

        int c = 5;
        String string = (10 % c == 0) ? "Factor of 10" : "Not a factor of 10";
        System.out.println(string);

        int x = 3;
        int y = 5;
        int v1 = (x>y) ? ((x*y==0) ? x : y) : ((x % y == 0) ? x : y);
        String v2 = (x  % y != 0) ? ((x>0) ? "+ve" : "-ve") : ((x * y > 0) ? "+ve" : "-ve");
        System.out.println(v1);
        System.out.println(v2);
    }
}
