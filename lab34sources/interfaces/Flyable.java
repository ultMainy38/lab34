package interfaces;

import enums.Harm;

public interface Flyable {
    public void flyAround();
    public void flyVertically(boolean direction);
    public void dive(Harm harm);
}
