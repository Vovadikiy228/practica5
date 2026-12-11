public class warriorjajaga extends jajagacharacter2 {

    public warriorjajaga(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack(jajagacharacter2 target) {
        int damage = 15;

        if (target instanceof warriorjajaga) {
            damage /= 2;
        }

        System.out.println(
                "Воин " + getName() + " атакует " +
                        target.getName() + "! Урон: " + damage
        );

        target.setHealth(target.getHealth() - damage);
    }
}