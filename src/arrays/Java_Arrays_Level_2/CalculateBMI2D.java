import java.util.*;
public class CalculateBMI2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of persons:");
        int number = sc.nextInt();
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];
        for (int i = 0; i < number; i++) {
            System.out.println("Enter weight in kg of person " + (i + 1));
            personData[i][0] = sc.nextDouble();
            System.out.println("Enter height in cm:");
            personData[i][1] = sc.nextDouble();
            if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                System.out.println("Invalid! Enter positive values.");
                i--;
            }
        }
        for (int i = 0; i < number; i++) {
            double heightInMeter = personData[i][1] / 100;
            personData[i][2] = personData[i][0] /
                (heightInMeter * heightInMeter);
            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 25) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] < 40) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Height: " + personData[i][1] + " cm");
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + weightStatus[i]);
        }
        sc.close();
    }
}