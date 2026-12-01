package com.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class AlexTest {
    @Test
    public void testAlex() throws Exception {
        Feline mockFeline = Mockito.mock(Feline.class);
        Alex alex = new Alex(mockFeline);

        assertEquals(0, alex.getKittens());
        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
        assertEquals(List.of("Марти", "Глория", "Мелман"), alex.getFriends());
    }
}