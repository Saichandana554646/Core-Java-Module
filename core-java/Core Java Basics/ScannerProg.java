package ScannerProgs;
import java.util.Scanner;
public class One {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int rollno = sc.nextInt();
        String branch = sc.nextLine();
        sc.nextLine();
        double gpa = sc.nextDouble();
        float f = sc.nextFloat();
        System.out.println("My name is: " + name);
        System.out.println("Bearing Roll Number: " +rollno);
        System.out.println("Branch name: " +branch);
        System.out.println("With a CGPA of: "+gpa);
        System.out.println("Float value: "+f);
        sc.close();
    }
}
