// Enemy.java
public class Enemy {
    private String type;
    private int health;
    private int attack;

    public Enemy(String type, int health, int attack) {
        this.type = type;
        this.health = health;
        this.attack = attack;
    }

    public String getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
    }

    public int attackPlayer() {
        return attack;
    }
}
