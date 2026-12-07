package month1_week1;

import java.util.Random;
import java.util.Scanner;

public class RandomNum {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scan = new Scanner(System.in);
        int randomNum = rand.nextInt(1, 101);
        int num, n = 0;

        do {
            System.out.println("Enter ur num from 1 to 100: ");

            num = scan.nextInt();
            if (randomNum > num) {
                System.out.println("Random number is bigger");
            } else if (randomNum < num) {
                System.out.println("Random number is smaller");
            }
            n++;
        } while (num != randomNum);
        System.out.println("Nice, u found it in " + n + " tries!");
    }
}
