import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Borrower:
        String borrower = sc.nextLine();
        // Letter:
        char letter = sc.next().charAt(0);
        // Days Overdue:
        double daysOverdue = sc.nextDouble();
        
        String booktype = "";
        double ratePerDay = '?';
        if (letter == 'R') {
            booktype = "Reserve";
            ratePerDay = 20.00;
        } else if (letter == 'F') {
            booktype = "Filipiniana";
            ratePerDay = 10.00;
        } else if (letter == 'C') {
            booktype = "Circulation";
            ratePerDay = 5.00;
        }
        
        System.out.printf("Borrower: %s%n", borrower);
        System.out.printf("Days Overdue: %d%n", (int) daysOverdue);
        double totalFine = ratePerDay * daysOverdue;
        System.out.printf("Fine: P%.2f%n", totalFine);
        if (totalFine >= 100.00) {
            System.out.printf("Borrowing: Suspended");
        } else {
            System.out.printf("Borrowing: Allowed");
        }
    }
}