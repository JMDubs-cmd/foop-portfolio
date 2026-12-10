import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Number of shirts ordered:
        int shirtsOrdered = sc.nextInt();
        String x = sc.nextLine();
        // Buyer name:
        String buyerName = sc.nextLine();
        // Shirt size:
        String shirtSize = sc.nextLine();
        char sizeLetter = shirtSize.charAt(0);
        // Amount paid:
        double paid = sc.nextDouble();
        
        int packsOfFive = shirtsOrdered / 5;
        int looseShirts = shirtsOrdered - (packsOfFive * 5);
        double shirtPrice = 285.00;
        double totalCost = shirtsOrdered * shirtPrice;
        double balance = totalCost - paid;
        double percentPaid = (paid / totalCost) * 100;
        boolean fullyPaid = paid >= totalCost;
        
        System.out.printf("Buyer: %s%n", buyerName);
        System.out.printf("Size: %c%n", sizeLetter);
        System.out.printf("Shirts: %d%n", shirtsOrdered);
        System.out.printf("Packs of 5: %d%n", packsOfFive);
        System.out.printf("Loose Shirts: %d%n", looseShirts);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", (int) percentPaid);
        System.out.printf("Fully Paid: %b", fullyPaid);
    }
}