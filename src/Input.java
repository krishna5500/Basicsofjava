import java.util.Arrays;
import java.util.Scanner;

public class Input
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER YOUR NAME:");
        String name= sc.nextLine();
        System.out.print("ENTER YOUR AGE:");
        int age=sc.nextInt();
        System.out.print("ENTER YOUR GENDER:");
        char gender=sc.next().charAt(0);
        System.out.print("ENTER YOUR PHONE NUMBER:");
        long number= sc.nextLong();

        System.out.println("..................................................................................");

        System.out.println("name = " + name);
        System.out.println("age = " + age);
        System.out.println("gender = " + gender);
        System.out.println("phone number = " + number);


    }
}
