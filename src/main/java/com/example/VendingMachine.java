package com.example;

import java.util.Map;
import java.util.function.Supplier;

public class VendingMachine {

    private static Map<String, Supplier<Snack>> snacks = Map.of(
        "Drink", Drink::new,
        "Chips", Chips::new,
        "ChocolateBar", ChocolateBar::new
    );

    public Snack getSnack(String snackType) {
        if (snacks.containsKey(snackType)) {
            return snacks.get(snackType).get();
        }
        else {
            throw new IllegalArgumentException("Snack type not found: " + snackType);
        }
    }


}
