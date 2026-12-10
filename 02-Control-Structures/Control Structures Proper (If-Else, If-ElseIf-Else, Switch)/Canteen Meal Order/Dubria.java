import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Meal Number:
        int mealNumber = sc.nextInt();
        // Quantity:
        int quantity = sc.nextInt();
        
        String meal = "";
        double price = 0.00;
        if (mealNumber == 1) {
            meal = "Chicken Adobo with Rice";
            price = 65.00;
        } else if (mealNumber == 2) {
            meal = "Pork Sinigang with Rice";
            price = 75.00;
        } else if (mealNumber == 3) {
            meal = "Pancit Canton";
            price = 45.00;
        } else if (mealNumber == 4) {
            meal = "Tortang Talong with Rice";
            price = 55.00;
        } else {
            System.out.print("Invalid meal number.");
        }
        
        if (mealNumber >= 1 && mealNumber <= 4) {
            double total = price * (double) quantity;
            System.out.printf("Meal: %s%n", meal);
            System.out.printf("Price: P%.2f%n", price);
            System.out.printf("Quantity: %d%n", quantity);
            System.out.printf("Total: P%.2f", total);
        }
    }
}