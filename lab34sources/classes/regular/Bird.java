package classes.regular;

import classes.abstr.Creature;
import classes.stat.RandomOperations;
import enums.BirdType;
import enums.Harm;
import exceptions.unchecked.IncorrectArgumentException;
import interfaces.Flyable;

public final class Bird extends Creature implements Flyable  {
    private final BirdType birdType;
    private int health;
    private final String[] SOUNDS = {"поёт!", "свистит~", "щебечет.."};
    private boolean alive;

    public Bird(int pos_x, int pos_y) throws IncorrectArgumentException {
        super(pos_x, pos_y);
        this.birdType = RandomOperations.choice(BirdType.values());
        this.health = birdType.getHealth();
        this.alive = true;
    }

    private void gainDamage(int dmg) {
        if (this.alive) {
            this.health -= dmg;
            System.out.printf("Птица получает %d урона", dmg);
            System.out.println();
            if (this.health <= 0) {
                System.out.printf("%s больше не с нами", birdType.getName());
                System.out.println();
                this.alive = false;
            }
        }
    }

    public String getName() {
        return this.birdType.getName();
    }
    public int getHealth() { return this.birdType.getHealth(); }
    public boolean isAlive() { return this.alive; }

    @Override
    public void makeSound() {
        if (this.alive) {
            System.out.printf("Птичка вдруг %s", RandomOperations.choice(SOUNDS));
            System.out.println();
        }
    }

    @Override
    public void flyAround() {
        if (this.alive) {
            System.out.printf("%s летает вокруг и зрит", birdType.getName());
            System.out.println();
            if (RandomOperations.checkChance(40)) {
                this.makeSound();
            }
        }
    }

    @Override
    public void dive(Harm harm) {
        if (this.alive) {
            System.out.printf("Бесстрашный %s пикирует!", birdType.getName());
            String aftermath = switch (harm) {
                case TERRIBLE -> "Это было его последнее пикирование...";
                case SEMICRITICAL -> "Больше так пикировать никогда не стоит...";
                case PRETTY_BAD -> "Пикирование явно отразилось на его здоровье..";
                case FEW_SCARS -> "В следующий раз стоит быть поаккуратнее!";
                case LIGHT -> "Прилив адреналина освежает!";
                case NO_DAMAGE -> "Безупречно, маэстро!";
                default -> "о нет как плохо";
            };
            System.out.println();
            System.out.println(aftermath);

            if (harm.getDamage() > 0) {
                if (RandomOperations.checkChance(99)) {
                    this.gainDamage(harm.getDamage());
                } else {
                    System.out.println("Невообразимо, но птица избежала урона после пикирования!");
                }
            }

        }
    }

    @Override
    public void flyVertically(boolean direction) {
        if (direction) {
            System.out.printf("%s взмывает высоко в небо!", birdType.getName());
            System.out.println();
        } else {
            if (RandomOperations.checkChance(30)) {
                this.dive(RandomOperations.choice(Harm.values()));
            } else {
                System.out.printf("%s близится к земле.", birdType.getName());
                System.out.println();
            }
        }
    }
}
