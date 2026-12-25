package com.example;

public class App {

    public static void main(String[] args) {
        
        Color red = new Red();
        var circle = new Circle(red);
        circle.getType();
        circle.getColor().get();;
        Color blue = new Blue();
        var square = new Square(blue);
        square.getType();
        square.getColor().get();
    }

}
