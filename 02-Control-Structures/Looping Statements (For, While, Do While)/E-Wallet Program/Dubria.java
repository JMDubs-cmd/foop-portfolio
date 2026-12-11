import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Balance: 
        double balance = sc.nextDouble();
        double cashIn = 0.00;
        double payment = 0.00;
        
        int choice = 0;
        while (choice != 4) {
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    // Cash In: 
                    cashIn = sc.nextDouble();
                    balance += cashIn;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, balance);
                    break;
                case 2:
                    // Payment: 
                    payment = sc.nextDouble();
                    if (payment <= balance) {
                        balance -= payment;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payment, balance);
                    } else {
                        System.out.printf("Payment declined. Not enough balance.%n");
                    }
                    break;
                case 3:
                    // Reads balance
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    // Exits
                    System.out.printf("Thank you! Final Balance: P%.2f%n", balance);
                    break;
                default:
                    System.out.printf("Invalid choice.%n");
            }
        }
        sc.close();
    }
}