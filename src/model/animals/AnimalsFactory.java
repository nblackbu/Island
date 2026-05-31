package model.animals;

import model.Animal;
import model.AnimalKind;

public class AnimalsFactory {
    private AnimalsFactory() {
    }

    public static Animal create(AnimalKind animalKind, int x, int y) {
        switch (animalKind) {
            case WOLF:
                return new Wolf(x, y);
            case RABBIT:
                return new Rabbit(x, y);
            case DUCK:
                return new Duck(x, y);
            default:
                System.out.println("Данный тип животных не добавлен в конфигурацию");
                return null;
        }
    }
}
