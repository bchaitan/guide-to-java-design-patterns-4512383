package com.example;

public class House {

    public static void main(String[] args) {

        var room = new BasicRoom();
        room.printFurniture();

        System.out.println();

        // create a room with a carpet and a couch
        var couchRoom = new RoomwithCouch(room);
        couchRoom.printFurniture();
        System.out.println();

        // create a room with a carpet, a couch and a table
        var tableRoom = new RoomwithTable(couchRoom);
        tableRoom.printFurniture();

    }

}
