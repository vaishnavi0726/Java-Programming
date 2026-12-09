import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Are you a citizen? (true/false): ");
        boolean citizen = sc.nextBoolean();

        if (age >= 18) {

            if (citizen == true) {
                System.out.println("Eligible to vote");
            } else {
                System.out.println("Not eligible - Citizenship required");
            }

        } else {
            System.out.println("Not eligible - Age must be 18 or above");
        }

        sc.close();
    }
}
   