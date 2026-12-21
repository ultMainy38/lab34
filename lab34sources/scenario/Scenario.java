package scenario;

import classes.recrd.BirdColony;
import classes.regular.Animal;
import classes.regular.Bird;
import classes.stat.*;
import enums.Harm;

import java.util.ArrayList;

public class Scenario {
    public static void main() {
        ArrayList<Animal> animals = AnimalsOfCoolaberg.createPopulation(10);
        int numberOfReactions = RandomOperations.randInt(1, 5);
        final double contrast = Sky.getContrast();
        ArrayList<Bird> birds = new ArrayList<Bird>();

        for (int i = 0; i < 15; i++) {
            birds.add(new Bird(5, 355));
        }

        BirdColony birdColony = new BirdColony(birds);
        birdColony.hangAbove(contrast);

        System.out.println("Несколько зверей реагируют быстро:");
        for (int i = 0; i < numberOfReactions; i++) {
            RandomOperations.choice(animals).makeSound();
        }
        RandomOperations.choice(animals).reactOnSky(contrast);

        System.out.println("Движется тучная армия впредь, блестит Кулабергской площади медь");
        birdColony.flyVertically(true);
        birdColony.move(0, -351);

        System.out.println("Кажется на площади пора собраться");
        int[] aim_pos = {5, 4};
        for (Animal animal : animals) {
            int[] curr_pos = animal.getPos();
            int x_move = aim_pos[0] - curr_pos[0];
            int y_move = aim_pos[1] - curr_pos[1];
            animal.move(x_move, y_move);
        }
        birdColony.flyAround();
        birdColony.flyVertically(false);
        birdColony.dive(Harm.NO_DAMAGE);

        System.out.println("К развязке история близка сейчас, звери решили что будет тотчас.");
        int option = RandomOperations.randInt(1, 2);
        switch (option) {
            case 1:
                System.out.println("Не могут звери птиц вторженье простить, смертельная битва спор сможет решить!");
                MortalCombat.fight(birdColony);
                break;
            case 2:
                System.out.println("Не успели звери ниче толком решить, так что сейчас только хаосу быть!");
                Chaos.beginChaos();
        }
        System.out.println("История подошла к концу.");
    }
}
