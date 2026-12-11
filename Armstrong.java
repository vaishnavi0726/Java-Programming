
import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int n = sc.nextInt();

        int original = n;
        int temp = n;
        int count = 0;
        int sum = 0;

        if (n < 0) {
            System.out.println("Not an Armstrong number");
        } else {
            do {
                count++;
                temp = temp / 10;
            } while (temp != 0);
            temp = n;
            do {
                int digit = temp % 10;
                sum = sum + (int) Math.pow(digit, count);
                temp = temp / 10;
            } while (temp != 0);

            if (sum == original) {
                System.out.println(original + " is an Armstrong number");
            } else {
                System.out.println(original + " is not an Armstrong number");
            }
        }

        sc.close();
    }
}
