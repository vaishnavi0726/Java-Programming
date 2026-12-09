 import java.util.Scanner;

public class ifelsestatement {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter your mark:");
        int mark = sc .nextInt();

        if (mark >= 35){
            System.out.println("pass");

        }else{
             System.out.println("fail");

        }
        
        sc.close();

    }
    
} 
    

