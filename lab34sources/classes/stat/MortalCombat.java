package classes.stat;

import classes.recrd.BirdColony;
import classes.regular.Bird;
import enums.Harm;

public final class MortalCombat {
    private MortalCombat() {}

    public static void fight(BirdColony colony) {
        System.out.println("Птичий базар обезумел и готов сражаться в битве пикирований!");
        while (colony.birds().size() > 1) {
            colony.dive(Harm.NO_DAMAGE);
            for (Bird bird : colony.birds()) {
                if (!bird.isAlive()) {
                    colony.birdRemove(bird);
                }
            }
            System.out.printf("На ринге остаются %d птиц!", colony.birds().size());
        }
        System.out.println("Битва окончерна!");
        Bird winner = colony.birds().getFirst();
        System.out.println("Победитель:" + winner.getName() + " ," + winner.getHealth() + " ХП");
    }
}
