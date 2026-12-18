package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AnimalTest {

    @Test
    public void testGetFoodHerbivore() throws Exception {
        Animal animal = new Animal();
        assertEquals(2, animal.getFood("Травоядное").size());
    }

    @Test
    public void testGetFoodPredator() throws Exception {
        Animal animal = new Animal();
        assertEquals(3, animal.getFood("Хищник").size());
    }

    // Этот тест закроет оставшиеся 50% веток
    @Test
    public void testGetFoodInvalidKindThrowsException() {
        Animal animal = new Animal();
        Exception exception = assertThrows(Exception.class, () -> {
            animal.getFood("Всеядное");
        });
        assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", exception.getMessage());
    } // добавил чтобы залисть
}