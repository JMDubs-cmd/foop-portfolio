import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        String itemName = itemName();
        double itemPrice = itemPrice();
        double weeklySavings = weeklySavings();
    }
    
    static String itemName() {
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
    
    static double itemPrice() {
        Scanner sc = new Scanner(System.in);
        return sc.nextDouble();
    }
    
    static double weeklySavings() {
        Scanner sc = new Scanner(System.in);
        return sc.nextDouble();
    }
    
    static void unusedCode() {
        Scanner sc = new Scanner(System.in);
        // Item Name: 
        String itemName = sc.nextLine();
        // Item Price: 
        double itemPrice = sc.nextDouble();
        // Weekly Savings: 
        double weeklySavings = sc.nextDouble();
        
        int weeks = 1;
        double totalSavingsCheck = weeklySavings;
        while (totalSavingsCheck <= itemPrice) {
            weeks++;
            totalSavingsCheck += weeklySavings;
        }
        
        int week = 1;
        double totalSavings = weeklySavings;
        while (totalSavings <= itemPrice) {
            System.out.printf("Week %d: P%.2f%n", week, totalSavings);
            week++;
            totalSavings += weeklySavings;
        }
        if (itemPrice % weeklySavings != 0) {
            System.out.printf("Week %d: P%.2f%n", week, totalSavings);
        }
        
        double extraMoney = totalSavings - itemPrice;
        
        System.out.printf("Item: %s%n", itemName);
        System.out.printf("Weeks Needed: %d%n", weeks);
        System.out.printf("Extra Money: P%.2f", extraMoney);
    }
}