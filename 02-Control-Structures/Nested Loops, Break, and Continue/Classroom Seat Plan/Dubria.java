import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // First floor: 
        int firstFloor = sc.nextInt();
        // Last floor: 
        int lastFloor = sc.nextInt();
        // Units per floor:
        int unitsPerFloor = sc.nextInt();
        int totalUnits = 0;
        int unitDesignation = 0;
        for (int floor = firstFloor; floor <= lastFloor; floor++) {
            if (floor == 13) {
                continue;
            }
            System.out.printf("Floor %d:", floor);
            for (int unit = 1; unit <= unitsPerFloor; unit++) {
                unitDesignation = floor * 100 + unit;
                System.out.printf("%5d", unitDesignation);
                totalUnits++;
            }
            System.out.println();
        }
        System.out.printf("Total Units: %d", totalUnits);
    }
}