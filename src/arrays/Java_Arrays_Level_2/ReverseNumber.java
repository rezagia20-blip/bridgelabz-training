import java.util.*;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = sc.nextInt();
        int temp = number;
        int count = 0;
        do {
            count++;
            temp = temp / 10;
        } while (temp != 0);
        int[] digits = new int[count];
        int[] reverse = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number = number / 10;
        }
        for (int i = 0; i < count; i++) {
            reverse[i] = digits[count - 1 - i];
        }
        System.out.println("Reversed number:");
        for (int i = 0; i < count; i++) {
            System.out.print(reverse[i]);
        }
        sc.close();
    }
}