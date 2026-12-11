import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Name:
        String name = sc.nextLine();
        // Weekly Allowance:
        double weeklyAllowance = sc.nextDouble();
        double dailyAllowance = weeklyAllowance / 5;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", weeklyAllowance);
        System.out.printf("Daily Allowance: P%.2f", dailyAllowance);
    }
}