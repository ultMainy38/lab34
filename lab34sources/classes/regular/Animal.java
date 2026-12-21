package classes.regular;

import classes.abstr.Creature;
import classes.stat.RandomOperations;
import enums.Beasts;
import enums.CoolabergHouses;
import exceptions.unchecked.IncorrectArgumentException;

public final class Animal extends Creature {
    private final Beasts beastType;

    public Animal() throws IncorrectArgumentException {
        int[] initial_pos = RandomOperations.choice(CoolabergHouses.values()).get_pos();
        super(initial_pos[0], initial_pos[1]);
        this.beastType = RandomOperations.choice(Beasts.values());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Animal animal = (Animal) o;
        return beastType == animal.beastType;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), beastType);
    }

    @Override
    public String toString() {
        return "Animal{" +
                "beastType=" + beastType +
                ", pos_x=" + getPos()[0] +
                ", pos_y=" + getPos()[1] +
                '}';
    }

    @Override
    public void makeSound() {
        String sound = switch (beastType) {
            case PIG -> "хрю-хрюшеньки!";
            case BEAR -> "грр-ар мёдик хочу мёдик";
            case BOAR -> "ХРРРРРРР-АААР";
            case DEER -> "ууу-ааааа";
            case WOLF -> "аууууууууууууу";
            case BEAVER -> "фрфрфрфрфр";
            case RABBIT -> "хщхщхщхщхщ";
            case SQUIRREL -> "фцфцфцфццф";
        };
        System.out.printf("Лесной зверь кричит: %s", sound);
        System.out.println();
    }

    public void reactOnSky(double contrast) {
        System.out.println("Смотря на небо, зверь говорит:");
        if (contrast == 0.1) {
            System.out.println(" там вместе с громом туча грядет...");
        } else if (contrast == 0.4) {
            System.out.println(" необычайно черная туча движется по серому небу...");
        } else if (contrast == 0.8) {
            System.out.println(" средь туч выделяется сильно одна, наступает на площадь, будто близка беда...");
        } else if (contrast == 1.0) {
            System.out.println(" средь ясности неба выделился ни раз огромный шар тьмы и уже мылит глаз...");
        } else {
            System.out.println(" о какая тучка прикол");
        }
    }
}