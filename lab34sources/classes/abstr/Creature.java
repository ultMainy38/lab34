package classes.abstr;

import exceptions.unchecked.IncorrectArgumentException;

public abstract class Creature {
    private int pos_x;
    private int pos_y;

    public Creature(int pos_x, int pos_y) throws IncorrectArgumentException {
        if (pos_x > 0 && pos_y > 0) {
            this.pos_x = pos_x;
            this.pos_y = pos_y;
        } else {
            throw new IncorrectArgumentException("Неправильный аргумент");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Creature creature = (Creature) o;
        return pos_x == creature.pos_x && pos_y == creature.pos_y;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(pos_x, pos_y);
    }

    @Override
    public String toString() {
        return "Creature{" +
                "pos_x=" + pos_x +
                ", pos_y=" + pos_y +
                '}';
    }

    public void move(int x, int y) throws IncorrectArgumentException {
        int[] curr_pos = getPos();
        int curr_x = curr_pos[0];
        int curr_y = curr_pos[1];
        this.setPos(curr_x + x, curr_y + y);
    }


    public abstract void makeSound();

    public int[] getPos() {
        return new int[] {this.pos_x, this.pos_y};
    }
    public void setPos(int x, int y) throws IncorrectArgumentException {
        if (x > 0 && y > 0) {
            this.pos_x = x;
            this.pos_y = y;
        } else {
            throw new IncorrectArgumentException("Неправильный аргумент");
        }
    }
}