package month1_week1;

import java.util.Scanner;

public class Task6While {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter ur num: ");
        int num = scan.nextInt();
        int curNum = Math.abs(num);
        int sum = 0, digitCount = 1;
        while (curNum != 0) {
            if ( curNum < 10) {
                sum += curNum;
                break;
            } else {
                sum += curNum % 10;
                curNum /= 10;
                digitCount++;
            }
        }
        System.out.println(num + " → Сумма цифр: " + sum + ", цифр: " + digitCount);
    }
}
