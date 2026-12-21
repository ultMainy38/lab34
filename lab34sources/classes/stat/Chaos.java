package classes.stat;

import classes.regular.Animal;
import enums.CoolabergHouses;

import java.util.ArrayList;

public final class Chaos {
    private Chaos() {}

    public static void beginChaos() {
        System.out.println("Секунды лишь слышны для тех, кто остается в рассудке");
        int seconds = 0;
        ArrayList<Animal> animals = AnimalsOfCoolaberg.createPopulation(RandomOperations.randInt(1, 50));
        for (Animal animal : animals) {
            for (int i = 0; i < RandomOperations.randInt(2, 100); i += RandomOperations.randInt(1, 5)) {
                if (RandomOperations.checkChance(50)) {
                    animal.makeSound();
                } else {
                    animal.reactOnSky(Sky.getContrast());
                }
                seconds++;
                System.out.println(seconds);
            }
        }
    }
}
