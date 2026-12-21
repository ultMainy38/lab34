package enums;

public enum Harm {
    TERRIBLE(100),
    SEMICRITICAL(40),
    PRETTY_BAD(20),
    LIGHT(10),
    FEW_SCARS(5),
    NO_DAMAGE(0);

    private final int damage;

    Harm(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }
}
