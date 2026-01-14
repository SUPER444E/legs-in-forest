package org.example;
import java.util.Set;

public class FourLeggedAnimal {
    // set of animals
    //'lion', 'deer', 'elephant', 'horse', 'dog', 'cat'
    private static final Set<String> fourLeggedAnimals = Set.of(
            "lion", "deer", "elephant", "horse", "dog", "cat"
    );
    public static int legCount(String[] animals) {
        //no null strings
        if (animals == null) {
            return 0;
        }
        int count = 0;
        for (String animal : animals) {
            if (animal ==null || animal.isEmpty()) {
                continue;
            }
            if (fourLeggedAnimals.contains(animal.toLowerCase().trim())) {
                count++;
            }
        }
        return count;
    }
}
