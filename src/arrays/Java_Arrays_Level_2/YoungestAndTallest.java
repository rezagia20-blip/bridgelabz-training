import java.util.*;
public class YoungestAndTallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];
        for (int i = 0; i < names.length; i++) {
            System.out.println("Enter age of " + names[i] + ":");
            ages[i] = sc.nextInt();
            System.out.println("Enter height of " + names[i] + ":");
            heights[i] = sc.nextDouble();
        }
        int youngest = 0;
        int tallest = 0;
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }
        System.out.println("Youngest friend: " + names[youngest]);
        System.out.println("Age: " + ages[youngest]);
        System.out.println("Tallest friend: " + names[tallest]);
        System.out.println("Height: " + heights[tallest]);
        sc.close();
    }
}