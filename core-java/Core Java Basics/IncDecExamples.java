public class IncDecExamples {
    public static void main(String[] args) {
        int c = 5;
        int x = (--c) - (++c) + c--;
        int y = (c++) * (--c) /4;
        int z = (++c) + (c--) - (c++);
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(c);
    }
}
