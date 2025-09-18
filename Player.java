// Player.java
import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private int health;
    private int attack;
    private int defense;
    private List<String> inventory;

    public Player(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        this.inventory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int dmg) {
        int damageTaken = dmg - defense;
        if (damageTaken < 0) damageTaken = 0;
        health -= damageTaken;
        if (health < 0) health = 0;
    }

    public int attackEnemy() {
        return attack;
    }

    public void addItem(String item) {
        inventory.add(item);
        System.out.println(name + " found " + item + "!");
    }

    public void showStatus() {
        System.out.println("Player: " + name + " | Health: " + health + " | Attack: " + attack + " | Defense: " + defense);
        if (!inventory.isEmpty()) {
            System.out.println("Inventory: " + inventory);
        }
    }
}
