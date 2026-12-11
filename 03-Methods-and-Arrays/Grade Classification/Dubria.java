import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pass = 0;
        int fail = 0;
        
        int count = sc.nextInt();
        int[] grades = new int[count];
        
        for (int i = 0; i < count; i++) {
            grades[i] = sc.nextInt();
            if (grades[i] >= 75) {
                pass++;
            } else {
                fail++;
            }
        }
        
        System.out.printf("Results:%n");
        System.out.printf("Pass: %d%n", pass);
        System.out.printf("Fail: %d%n", fail);
    }
}