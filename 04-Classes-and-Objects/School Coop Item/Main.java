import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        double price = scan.nextDouble();
        int stock = scan.nextInt();
        double newPrice = scan.nextDouble();
        
        CoopItem item = new CoopItem(name, price, stock);
        item.showInfo();
        item.setPrice(newPrice);
        System.out.printf("After price update:%n");
        item.showInfo();
    }
}