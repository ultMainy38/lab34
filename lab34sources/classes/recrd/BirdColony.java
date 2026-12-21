package classes.recrd;

import classes.regular.Bird;
import classes.stat.RandomOperations;
import enums.Harm;
import interfaces.Flyable;

import java.util.ArrayList;

public record BirdColony(ArrayList<Bird> birds) implements Flyable {
    public ArrayList<String> birdNames() {
        ArrayList<String> names = new ArrayList<String>();
        for (Bird bird : this.birds) {
            names.add(bird.getName());
        }
        return names;
    }
    public void birdRemove(Bird bird) {
        this.birds.remove(bird);
    }

    public void hangAbove(double contrast) {
        System.out.println("Тучка повисла в небе");
        if (RandomOperations.checkChance((int)(100 * contrast))) {
            System.out.println("Она выделялась на фоне остального неба, имена нескольких существ прозвучали..");
            ArrayList<String> bNames = this.birdNames();
            for (int i = 0; i < 3; i++) {
                System.out.println(RandomOperations.choice(bNames));
            }
        }
        else {
            System.out.println("Впрочем, кому это интересно, ее еле видно");
        }
    }

    public void move(int x, int y) {
        for (Bird bird : this.birds()) {
            bird.move(x, y);
        }
        System.out.println("Птичий базар грядет!");
    }

    @Override
    public void flyAround() {
        for (Bird bird : this.birds) {
            bird.flyAround();
        }
    }

    @Override
    public void flyVertically(boolean direction) {
        for (Bird bird: this.birds) {
            bird.flyVertically(direction);
        }
    }

    @Override
    public void dive(Harm harm) {
        for (Bird bird : this.birds) {
            Harm harm1 = RandomOperations.choice(Harm.values());
            bird.dive(harm1);
        }
    }
}