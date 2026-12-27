package com.example;

public class App {

    public static void main(String[] args) {

        var india = new Country("India");
        var poland = new Country("Poland");
        var nigeria = new Country("Nigeria");
        var canada = new Country("Canada");
        var argentina = new Country("Argentina");

        var inventory = new Inventory(new Country[] { india, poland, canada, argentina, nigeria });
        for (var country : inventory) {
            System.out.println(country.getName());
        }

    }

}
