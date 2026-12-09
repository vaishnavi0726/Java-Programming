import java.util.Scanner;

public class ifstatement {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter your age:");

        int age = sc .nextInt();

        if (age >= 18){
            System.out.println("you are Eligible is vote");
        }
        sc.close();

    }
    
}