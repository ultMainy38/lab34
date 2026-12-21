package enums;

public enum BirdType {
    GOLDFINCH(50, "Щегол"),
    LARK(75, "Жаворонок"),
    FINCH(100, "Скворец");

    private final int health;
    private final String name;

    BirdType(int health, String name) {
        this.health = health;
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }
}
