public abstract class jajagacharacter2 {
    private String name;
    private int health;

    public jajagacharacter2(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.max(0, health);
    }

    public abstract void attack(jajagacharacter2 target);

    public boolean isAlive() {
        return health > 0;
    }
}