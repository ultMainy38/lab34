package enums;

public enum CoolabergHouses {
    NORTH_WEST(1, 1),
    NORTH_EAST(1, 9),
    NORTH(5, 1),
    WEST(2, 4),
    SOUTH_WEST(2, 7),
    SOUTH(5, 8),
    SOUTH_EAST(8, 6),
    EAST(10, 4);

    private final int pos_x;
    private final int pos_y;

    CoolabergHouses(int pos_x, int pos_y) {
        this.pos_x = pos_x;
        this.pos_y = pos_y;
    }

    public int[] get_pos() {
        return new int[] {this.pos_x, this.pos_y};
    }
}