package month1_week1;

import java.util.Scanner;

public class Task1Card {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name;
        int age;
        double height;
        boolean isStuding;
        int ageAfter5Years;

        System.out.println("Enter ur name:");
        name = scanner.nextLine();
        System.out.println("Enter ur age:");
        age = scanner.nextInt();
        System.out.println("Enter ur height:");
        height = scanner.nextDouble();
        System.out.println("Are u studing now? Enter Y - yes/ N - no");
        isStuding = scanner.next().equalsIgnoreCase("Y");
        System.out.println("Name: " + name + "\nAge: " + age + "\nHeight: " + height + "\nisStuding: " + isStuding + "\nAfter 5 years u'll be: " + (5 + age));
    }
}
