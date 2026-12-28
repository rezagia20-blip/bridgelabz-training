import java.util.*;
public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of students:");
        int number = sc.nextInt();
        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentage = new double[number];
        String[] grade = new String[number];
        for (int i = 0; i < number; i++) {
            System.out.println("Enter marks of student " + (i + 1));
            System.out.println("Physics:");
            physics[i] = sc.nextDouble();
            System.out.println("Chemistry:");
            chemistry[i] = sc.nextDouble();
            System.out.println("Maths:");
            maths[i] = sc.nextDouble();
            if (physics[i] < 0 || chemistry[i] < 0 || maths[i] < 0 ||
                physics[i] > 100 || chemistry[i] > 100 || maths[i] > 100) {
                System.out.println("Invalid marks! Enter again.");
                i--;
            }
        }
        for (int i = 0; i < number; i++) {
            percentage[i] = (physics[i] + chemistry[i] + maths[i]) / 3;
            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }
        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + physics[i]);
            System.out.println("Chemistry: " + chemistry[i]);
            System.out.println("Maths: " + maths[i]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }
        sc.close();
    }
}