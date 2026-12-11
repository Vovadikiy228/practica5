public class mainjajaga {
    public static void main(String[] args) {
        warriorjajaga warriorjajaga1 = new warriorjajaga("Свинья из майна", 100);
        warriorjajaga warriorjajaga2 = new warriorjajaga("Жириновский", 100);

        jajagamage mage1 = new jajagamage("Высшая образование", 80, 100);
        jajagamage mage2 = new jajagamage("Эпштейн", 80, 100);

        jajaga1 arena = new jajaga1();

        arena.addParticipant(warriorjajaga1);
        arena.addParticipant(warriorjajaga2);
        arena.addParticipant(mage1);
        arena.addParticipant(mage2);

        arena.startBattle();

        System.out.println(
                "\nОбщее количество боёв: " +
                        jajaga1.getTotalBattles()
        );
    }
}