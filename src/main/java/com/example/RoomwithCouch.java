package com.example;

public class RoomwithCouch extends RoomDecorator {
    public RoomwithCouch(Room room) {
        super(room);
    }

    @Override
    public void printFurniture() {
        super.printFurniture();
        System.out.println("Couch");
    }
}
