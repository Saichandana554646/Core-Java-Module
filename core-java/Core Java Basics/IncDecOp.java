public class IncDecOp {
    public static void main(String[] args){
        int a = 4;
        int b = (a++) + (++a);
        int c = (++a) - (a++);
        int d = (--a) + (a++) - (a--);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(a);
    }
}
