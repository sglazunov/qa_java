package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LionParametrizedTest {
    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    public void testDoesHaveManeParametrized(String sex) throws Exception {
        Feline mockFeline = Mockito.mock(Feline.class);
        Lion lion = new Lion(sex, mockFeline);
        boolean expectedMane = sex.equals("Самец");
        assertEquals(expectedMane, lion.doesHaveMane());
    }
} // добавил чтобы залисть