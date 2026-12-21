package classes.stat;

import classes.regular.Animal;

import java.util.ArrayList;

public final class AnimalsOfCoolaberg {
    private AnimalsOfCoolaberg() {}

    public static ArrayList<Animal> createPopulation(int count) {
        ArrayList<Animal> animals = new ArrayList<Animal>();
        for (int i = 0; i < count; i++) {
            animals.add(new Animal());
        }
        return animals;
    }
}
