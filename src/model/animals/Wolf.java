package model.animals;

import model.AnimalKind;
import model.Predator;

public class Wolf extends Predator {
    public Wolf(int x, int y) {
        super(AnimalKind.WOLF, x, y);
    }
}
