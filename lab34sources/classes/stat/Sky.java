package classes.stat;

public final class Sky {
    private Sky() {}

    public static double getContrast() {
        String[] negativity_options = {"чистое", "переменчивое", "облачное", "пасмурное", "грозовое"};
        String current_option = RandomOperations.choice(negativity_options);
        System.out.printf("Небо было %s.", current_option);
        System.out.println();
        double contrast = switch (current_option) {
            case "чистое" -> 1.0;
            case "переменчивое" -> getContrast();
            case "облачное" -> 0.8;
            case "пасмурное" -> 0.4;
            case "грозовое" -> 0.1;
            default -> 0.0;
        };
        return contrast;
    }
}