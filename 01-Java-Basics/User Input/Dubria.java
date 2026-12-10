import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double PASSING = 75.00;
        
        // Enter your name:
        String name = sc.nextLine();
        // Written Work:
        final double WW = sc.nextDouble();
        // Performance Task:
        final double PT = sc.nextDouble();
        
        double gradeBeforeExam = (WW * 0.2) + (PT * 0.5);
        double examScoreNeeded = (PASSING - gradeBeforeExam) / 0.3;
        double highestPossibleGrade = gradeBeforeExam + (100 * 0.3);
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", WW);
        System.out.printf("Performance Task: %.2f%n", PT);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examScoreNeeded);
        System.out.printf("Highest Possible Score: %.2f", highestPossibleGrade);
        
    }
}