package service;

import model.Animal;
import model.AnimalKind;
import model.Cell;
import model.animals.TickCounters;

public class ReproduceService {
    public void reproduce (Animal animal, Cell cell) {
        // 1. Посмотреть сколько животных в клетке
        // 2. И если их больше 2-х - можем разможниться
        // можно кинуть рандом > 50 - размонажаемся
        // 3. AnimalsFactory.create

        TickCounters.bornAnimals++;
    }
}
