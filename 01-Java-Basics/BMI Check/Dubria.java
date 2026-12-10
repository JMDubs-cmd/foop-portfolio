import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        // Enter your name:
        String name = sc.nextLine();
        // Weight (in kg):
        double weight = sc.nextDouble();
        // Height (in cm):
        double cmHeight = sc.nextDouble();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        double mHeight = cmHeight / 100;
        System.out.printf("Height: %.2f m%n", mHeight);
        double bmi = weight / (mHeight * mHeight);
        System.out.printf("BMI: %.2f%n", bmi);
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        System.out.printf("Normal BMI: %b", normal);
    }
}