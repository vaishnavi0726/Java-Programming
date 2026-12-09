
import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m1, m2, m3, m4, m5;
        int total;
        double average;

        System.out.print("Enter Mark 1: ");
        m1 = sc.nextInt();

        System.out.print("Enter Mark 2: ");
        m2 = sc.nextInt();

        System.out.print("Enter Mark 3: ");
        m3 = sc.nextInt();

        System.out.print("Enter Mark 4: ");
        m4 = sc.nextInt();

        System.out.print("Enter Mark 5: ");
        m5 = sc.nextInt();

        total = m1 + m2 + m3 + m4 + m5;

        average = total / 5.0;

        System.out.println("Total Marks = " + total);
        System.out.println("Average Marks = " + average);

        sc.close();
    }
}
