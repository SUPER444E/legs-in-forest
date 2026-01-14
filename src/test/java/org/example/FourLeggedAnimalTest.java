package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class FourLeggedAnimalTest {

    @Test
    public void givenArray () {
        String[] animals = {"lion", "dog", "snake"};
        int expected = 2;
        int actual = FourLeggedAnimal.legCount(animals);
        assertEquals(expected,actual);
    }

    @Test
    public void GivenArray2() {
        String[] animals = {"lion", "dog","dog","snake"," dog"};
        int expected = 4;
        int actual = FourLeggedAnimal.legCount(animals);
        assertEquals(expected,actual);
    }

    @Test
    public void GivenArray3() {
        String[] animals = {"human", "duck"};
        int expected = 0;
        int actual = FourLeggedAnimal.legCount(animals);
        assertEquals(expected, actual);
    }

    @Test
    public void givenNullArray () {
        String[] animals = null;
        int expected = 0;
        int actual = FourLeggedAnimal.legCount(animals);
        assertEquals(expected,actual);
    }

    @Test
    public void givenCaseSensitive () {
        String[] animals = {"lIOn", "dOg", "sNakE"};
        int expected = 2;
        int actual = FourLeggedAnimal.legCount(animals);
        assertEquals(expected,actual);
    }
    @Test
    public void givenEmpty () {
        String[] animals = {""," ", "dog", "snake"};
        int expected = 1;
        int actual = FourLeggedAnimal.legCount(animals);
        assertEquals(expected,actual);
    }

    @Test
    public void givenMixedArray() {
        String[] animals = {"snake","0","dog",null,"lion"};
        int expected = 2;
        int actual = FourLeggedAnimal.legCount(animals);
        assertEquals(expected,actual);
    }



}
