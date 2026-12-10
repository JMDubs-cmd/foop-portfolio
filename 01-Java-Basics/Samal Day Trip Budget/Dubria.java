import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Leader:
        String leaderName = sc.nextLine();
        // Group Size:
        int groupSize = sc.nextInt();
        // Travel Time:
        double travelTime = sc.nextDouble();
        int travelHours = (int) travelTime / 60;
        int travelMinutes = (int) travelTime % 60;
        // Budget Per Person:
        double budgetPerPerson = sc.nextDouble();
        
        double boatFare = 30.00;
        double entranceFee = 150.00;
        double cottage = 1500.00;
        
        double totalBoatFare = boatFare * groupSize * 2;
        double totalEntranceFee = entranceFee * groupSize;
        double total = totalBoatFare + totalEntranceFee + cottage;
        double perPerson = total / (int) groupSize;
        
        boolean withinBudget = (perPerson < budgetPerPerson);
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", leaderName);
        System.out.printf("Group Size: %d%n", groupSize);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", totalBoatFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", totalEntranceFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.printf("Travel Time: %d hr %d min%n", (int) travelHours, (int) travelMinutes);
        System.out.printf("Within Budget: %b", withinBudget);
    }
}