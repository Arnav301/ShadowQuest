// Game.java
import java.util.Random;
import java.util.Scanner;

public class Game {
    private Player player;
    private Random rand = new Random();
    private Scanner scanner = new Scanner(System.in);

    public Game(String playerName) {
        this.player = new Player(playerName, 100, 15, 5);
    }

    public void start() {
        System.out.println("🎮 Welcome, " + player.getName() + "! Let the adventure begin.");
        char choice;

        do {
            System.out.println("\nChoose an action: [e] Explore, [s] Status, [q] Quit");
            choice = scanner.next().charAt(0);

            switch (choice) {
                case 'e':
                    exploreRoom();
                    break;
                case 's':
                    player.showStatus();
                    break;
                case 'q':
                    System.out.println("Exiting game...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 'q' && player.isAlive());

        if (!player.isAlive()) {
            System.out.println("☠️ You have fallen in battle. Game Over!");
        }
    }

    private void exploreRoom() {
        int event = rand.nextInt(3); // 0 = enemy, 1 = treasure, 2 = empty

        if (event == 0) {
            Enemy enemy = new Enemy("Goblin", 40, 10);
            System.out.println("⚔️ A wild " + enemy.getType() + " appears!");
            battle(enemy);
        } else if (event == 1) {
            player.addItem("Healing Potion");
        } else {
            System.out.println("The room is empty...");
        }
    }

    private void battle(Enemy enemy) {
        while (enemy.isAlive() && player.isAlive()) {
            System.out.println("\n[1] Attack | [2] Run");
            int choice = scanner.nextInt();

            if (choice == 1) {
                enemy.takeDamage(player.attackEnemy());
                System.out.println("You attack the " + enemy.getType() + "! Enemy health: " + enemy.getHealth());

                if (enemy.isAlive()) {
                    player.takeDamage(enemy.attackPlayer());
                    System.out.println("The " + enemy.getType() + " attacks you! Your health: " + player.getHealth());
                }
            } else if (choice == 2) {
                System.out.println("You fled from battle!");
                return;
            }
        }

        if (!enemy.isAlive()) {
            System.out.println("✅ You defeated the " + enemy.getType() + "!");
        }
    }
}
