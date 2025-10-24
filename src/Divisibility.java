import java.util.Scanner;

public class Divisibility
{
    public static void main(String[] args) {
        System.out.print(" ENETR NUMBER:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();

        if(a%2==0&&a%3==0){
            System.out.println(a+" is even and divisible by 3");
        }
        else {
            System.out.println(a+"  not even");
        }
    }
}
