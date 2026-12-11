import java.util.ArrayList;
import java.util.Random;

public class jajaga1 {
    private static int totalBattles = 0;

    private ArrayList<jajagacharacter2> participants;
    private Random random = new Random();

    public jajaga1() {
        participants = new ArrayList<>();
    }

    public void addParticipant(jajagacharacter2 c) {
        participants.add(c);
    }

    public static int getTotalBattles() {
        return totalBattles;
    }

    private int countAlive() {
        int count = 0;

        for (jajagacharacter2 jajagajajagacharacter22 : participants) {
            if (jajagajajagacharacter22.isAlive()) {
                count++;
            }
        }

        return count;
    }

    private jajagacharacter2 selectTarget(jajagacharacter2 attacker) {
        ArrayList<jajagacharacter2> targets = new ArrayList<>();

        for (jajagacharacter2 jajagajajagacharacter22 : participants) {
            if (jajagajajagacharacter22.isAlive() && jajagajajagacharacter22 != attacker) {
                targets.add(jajagajajagacharacter22);
            }
        }

        if (targets.isEmpty()) {
            return null;
        }

        return targets.get(random.nextInt(targets.size()));
    }

    public void startBattle() {
        if (countAlive() < 2) {
            System.out.println("достаточно участников!");
            return;
        }

        totalBattles++;

        int round = 1;

        while (countAlive() >= 2) {
            System.out.println("\nраунд " + round);

            boolean damageDealt = false;

            for (jajagacharacter2 attacker : participants) {
                if (!attacker.isAlive()) {
                    continue;
                }

                jajagacharacter2 target = selectTarget(attacker);

                if (target == null) {
                    break;
                }

                int previousHealth = target.getHealth();

                attacker.attack(target);

                if (target.getHealth() < previousHealth) {
                    damageDealt = true;
                }

                if (!target.isAlive()) {
                    System.out.println(
                            target.getName() + " упал и обосрался."
                    );
                }
            }

            if (!damageDealt) {
                System.out.println("ничья.");
                break;
            }

            round++;
        }

        System.out.println("\nРезультаты сражения:");

        for (jajagacharacter2 jajagajajagacharacter22 : participants) {
            if (jajagajajagacharacter22.isAlive()) {
                if (countAlive() == 1) {
                    System.out.println(
                            "Победитель пофакту: " + jajagajajagacharacter22.getName()
                    );
                }

                System.out.println(
                        jajagajajagacharacter22.getName() +
                                " выжил. Здоровье: " +
                                jajagajajagacharacter22.getHealth()
                );
            } else {
                System.out.println(
                        jajagajajagacharacter22.getName() + " погиб."
                );
            }
        }
    }
}