import java.util.Scanner;

public class Age
{
    public static void main(String[] args) {

        System.out.print("ENETR YOUR AGE:");
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();

        if(age<12){
            System.out.println(age+" "+ " is child");
        }
        else if(age>12&&age<=18){
            System.out.println(age+" "+ " is teenager");
        }
        else{
            System.out.println(age+" "+ " is adult");
        }
    }

}