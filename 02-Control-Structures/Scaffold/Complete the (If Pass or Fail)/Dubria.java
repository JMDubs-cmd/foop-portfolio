import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Name:
        String name = sc.nextLine();
        // Grade:
        int grade = sc.nextInt();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Grade: %d%n", grade);
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
    }
}