import java.util.Scanner;

public class variables {
    static void main(String[] args) {
        System.out.println("Hello , Variable");
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Age");
        int a = sc.nextInt();

        sc.nextLine();
        System.out.println("Enter your Name");
        String s = sc.nextLine();

        System.out.println("Enter your Marks");
        float f = sc.nextFloat();

        System.out.println("Enter your percentage");
        double d = sc.nextDouble();

        System.out.println("Enter your Number");
        long l = sc.nextLong();

        System.out.println("Are You a Student");
        boolean Student =sc.nextBoolean();


        System.out.println("\n-----your Details-------");

        System.out.println("Age= " + a);
        System.out.println("Name= " + s);
        System.out.println("marks= " + f);
        System.out.println("percentage= " + d);
        System.out.println("number= " + l);
        System.out.println("Student= " + Student);


    }
}