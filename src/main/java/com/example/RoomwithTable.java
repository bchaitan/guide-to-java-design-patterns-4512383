package com.example;

public class RoomwithTable extends RoomDecorator {
    public RoomwithTable(Room room) {
        super(room);
    }

    @Override
    public void printFurniture() {
        super.printFurniture();
        System.out.println("Table");
    }
}
