import java.util.*;
public class DigitFrequency {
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
        int[] frequency = new int[10];

        for (int i = 0; i < count; i++) {
            digits[i] = number % 10;
            number = number / 10;
        }
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " times");
            }
        }
        sc.close();
    }
}