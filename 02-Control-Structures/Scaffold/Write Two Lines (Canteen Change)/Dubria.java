import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Meal Price:
        double mealPrice = sc.nextDouble();
        // Meal Quantity:
        int mealQuantity = sc.nextInt();
        // Cash:
        double cash = sc.nextDouble();
        
        double total = mealPrice * (double) mealQuantity;
        double change = cash - total;
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f", change);
    }
}