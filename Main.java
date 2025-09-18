// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your hero's name: ");
        String name = scanner.nextLine();

        Game game = new Game(name);
        game.start();
    }
}
