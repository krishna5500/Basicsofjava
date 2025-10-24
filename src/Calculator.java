import java.util.Scanner;

public class Calculator
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER FIRST NUMBER:");
        int a=sc.nextInt();
        System.out.print("ENTER SECOND NUMBER:");
        int b= sc.nextInt();
        System.out.print("enter operation like(+,-,*,/)::");
        String sym=sc.next();
         int res;

         switch (sym){
             case "+":res=a+b;
                 System.out.println("addition is:" +res);
                 break;

             case "-":res=a-b;
                 System.out.println("subtraction is:" +res);
                 break;

             case "*":res=a*b;
                 System.out.println("multiplication is:" +res);
                 break;

             case "/":res=a/b;
                 System.out.println("division is:" +res);

             default:
                 System.out.println("invalid operator");
                 break;

         }
    }
}
