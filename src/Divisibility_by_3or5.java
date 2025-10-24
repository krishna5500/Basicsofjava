import java.util.Scanner;

public class Divisibility_by_3or5
{

        public static void main(String[] args)
        {
            System.out.print(" ENTER NUMBER:");
            Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();

            if(a%3==0||a%5==0){
                System.out.println(a+" divisible by 3 or 5");
            }
            else {
                System.out.println(a+"  not divisible by 3 or 5");
            }
        }
    }


