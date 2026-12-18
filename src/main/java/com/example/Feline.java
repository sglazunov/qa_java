package com.example;

import java.util.List;

public class Feline extends Animal implements Predator {
    public int getKittens() {
        return 1;
    }

    @Override
    public List<String> eatMeat() throws Exception {
        return getFood("Хищник");
    }
} // добавил чтобы залисть