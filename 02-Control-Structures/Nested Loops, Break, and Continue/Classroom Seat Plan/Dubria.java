import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Rows: 
        int rows = sc.nextInt();
        // Seats per row: 
        int cols = sc.nextInt();
        int seat = 0;
        for (int row = 1; row <= rows; row++) {
            System.out.printf("Row %d:", row);
            for (int col = 1; col <= cols; col++) {
                seat++;
                System.out.printf("%4d", seat);
            }
            System.out.printf("%n");
        }
        System.out.printf("Total Seats: %d", seat);
    }
}