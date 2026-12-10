public class Dubria {
    public static void main(String[] args) {
        int totalSeconds = 4000;
        int seconds = totalSeconds % 60;
        int totalMinutes = totalSeconds / 60;
        int minutes = totalMinutes % 60;
        int hours = totalMinutes / 60;
        
        int quizScore1 = 85;
        int quizScore2 = 90;
        int quizScore3 = 78;
        float scoreAverage = ((float) quizScore1 + (float) quizScore2 + (float) quizScore3) / 3;
        
        boolean isSecondsEven = (totalSeconds % 2 == 0);
        
        System.out.printf("%d seconds = %d hr %d min %d sec%n", totalSeconds, hours, minutes, seconds);
        System.out.printf("Average of %d, %d, %d = %f%n", quizScore1, quizScore2, quizScore3, scoreAverage);
        System.out.printf("Is %d even? %b", totalSeconds, isSecondsEven);
    }
}