
import java.util.Scanner;

public class dowhile1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("-- MENU --");
            System.out.println("1. Home");
            System.out.println("2. Profile");
            System.out.println("3. Settings");
            System.out.println("4. Exit");

            choice = scanner.nextInt();
        } while (choice != 0);
        System.out.println("Program Exited");
        sc .close();
    }
}
