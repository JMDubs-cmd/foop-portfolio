import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double TURON_PRICE = 15.00;
        final int TURON_STOCK = 120;
        // Days:
        int days = sc.nextInt();
        int pieces = 0;
        int totalPieces = 0;
        int soldOutDays = 0;
        for (int day = 1; day <= days; day++) {
            // Day x: y pieces
            pieces = sc.nextInt();
            totalPieces += pieces;
            System.out.printf("Day %d: %d pieces%n", day, pieces);
            if (pieces >= TURON_STOCK) {
                soldOutDays++;
            }
        }
        System.out.printf("Total Pieces: %d%n", totalPieces);
        
        double totalSales = (double) (TURON_PRICE * totalPieces);
        double average = (double) totalPieces / days;
        System.out.printf("Total Sales: P%.2f%n", totalSales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.printf("Sold-Out Days: %d", soldOutDays);
    }
}