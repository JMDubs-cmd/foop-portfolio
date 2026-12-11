import java.util.Scanner;

public class Dubria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Exercise: 
        String exercise = sc.nextLine();
        // Sets: 
        int sets = sc.nextInt();
        // Reps: 
        int reps = sc.nextInt();
        int totalReps = sets * reps;
        
        System.out.printf("Exercise: %s%n", exercise);
        for (int set = 1; set <= sets; set++) {
            System.out.printf("Set %d:", set);
            for (int rep = 1; rep <= reps; rep++) {
                System.out.printf(" %d", rep);
            }
            System.out.printf("%n");
        }
        System.out.printf("Total Reps: %d", totalReps);
        sc.close();
    }
}