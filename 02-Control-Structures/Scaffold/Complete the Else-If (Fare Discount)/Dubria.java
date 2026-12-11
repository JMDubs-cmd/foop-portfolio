import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Passenger Code:
        char passengerCode = sc.next().charAt(0);
        String passengerType = "";
        if (passengerCode == 'S') {
            passengerType = "Student";
        } else if (passengerCode == 'C') {
            passengerType = "Senior Citizen";
        } else if (passengerCode == 'P') {
            passengerType = "PWD";
        } else if (passengerCode == 'R') {
            passengerType = "Regular";
        }
        
        double fare = 13.00;
        if (passengerType != "Regular") {
            fare -= (fare * 0.2);
        }
        
        System.out.printf("Passenger: %s%n", passengerType);
        System.out.printf("Fare: P%.2f", fare);
    }
}