import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Name:
        String name = sc.nextLine();
        // First Quarter Grade:
        double firstQuarterGrade = sc.nextInt();
        // Second Quarter Grade:
        double secondQuarterGrade = sc.nextInt();
        // Third Quarter Grade:
        double thirdQuarterGrade = sc.nextInt();
        // Fourth Quarter Grade:
        double fourthQuarterGrade = sc.nextInt();
        double average = (firstQuarterGrade + secondQuarterGrade + thirdQuarterGrade + fourthQuarterGrade) / 4;
        
        String descriptor = "";
        if (average >= 90.00) {
            descriptor = "Outstanding";
        } else if (average >= 85.00 && average < 90.00) {
            descriptor = "Very Satisfactory";
        } else if (average >= 80.00 && average < 85.00) {
            descriptor = "Satisfactory";
        } else if (average >= 75.00 && average < 80.00) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did Not Meet Expectations";
        }
        
        String remarks = "";
        if (average >= 75.00) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        
        String honor = "";
        if (average >= 98.00) {
            honor = "With Highest Honors";
        } else if (average >= 95.00 && average < 98.00) {
            honor = "With High Honors";
        } else if (average >= 90.00 && average < 95.00) {
            honor = "With Honors";
        } else {
            honor = "None";
        }
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Descriptor: %s%n", descriptor);
        System.out.printf("Remarks: %s%n", remarks);
        System.out.printf("Honor: %s", honor);
    }
}