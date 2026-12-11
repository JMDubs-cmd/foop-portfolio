import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] favNumbers = new int[5];
        
        for (int i = 0; i < 5; i++) {
            favNumbers[i] = sc.nextInt();
        }
        
        System.out.printf("Your favorite numbers are:%n");
        for (int i = 0; i < 5; i++) {
            System.out.printf("Number %d: %d%n", i + 1, favNumbers[i]);
        }
    }
}