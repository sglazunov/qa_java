package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CatTest {
    @Test
    public void testGetSound() {
        Cat cat = new Cat();
        assertEquals("Мяу", cat.getSound());
    }
} // добавил чтобы залисть