import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Days: 
        final int GOAL = 10000;
        int days = sc.nextInt();
        int total = 0;
        int goalDays = 0;
        int steps = 0;
        for (int day = 1; day <= days; day++) {
            steps = sc.nextInt();
            System.out.printf("Day %d: %d steps%n", day, steps);
            total += steps;
            if (steps >= GOAL) {
                goalDays++;
            }
        }
        double average = (double) total / days;
        
        System.out.printf("Total Steps: %d%n", total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.printf("Days Goal Reached: %d", goalDays);
    }
}