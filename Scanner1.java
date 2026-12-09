
import java.util.Scanner;

public class Scanner1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine(); // Consume leftover newline

        System.out.print("Enter your hobby: ");
        String hobby = sc.nextLine();

        System.out.print("Enter your favourite color: ");
        String favouritecolor = sc.nextLine();

        System.out.print("Enter your city: ");
        String city = sc.nextLine();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Hobby: " + hobby);
        System.out.println("Favourite Color: " + favouritecolor);
        System.out.println("City: " + city);

        sc.close();
    }
}
