package com.example;

public class Garden {

    public static void main(String[] args) {

        var sunflower1 = FlowerFlyweight.getFlower("Sunflower");
        var sunflower2 = FlowerFlyweight.getFlower("Sunflower");
        var sunflower3 = FlowerFlyweight.getFlower("Sunflower");
        System.out.println(sunflower1);
        System.out.println(sunflower2);
        System.out.println(sunflower3);

        var rose1 = FlowerFlyweight.getFlower("Rose");
        var rose2 = FlowerFlyweight.getFlower("Rose");
        var rose3 = FlowerFlyweight.getFlower("Rose");
        System.out.println(rose1);
        System.out.println(rose2);
        System.out.println(rose3);

    }

}
