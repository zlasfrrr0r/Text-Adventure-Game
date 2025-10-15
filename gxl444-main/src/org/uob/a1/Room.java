package org.uob.a1;

public class Room {

    private String name;
    private String description;
    private char symbol;
    private Position position;

    // Constructor Class
    public Room(String name, String description, char symbol, Position position) {
        this.name = name;
        this.description = description;
        this.symbol = symbol;
        this.position = position;
    }

    // Getter method- returns name attribute of the object
    public String getName() {
        return this.name;
    }

    // Getter method- returns description attribute of the object
    public String getDescription() {
        return this.description;
    }

    // Getter method- returns symbol attribute of the object
    public char getSymbol() {
        return symbol;
    }

    // Getter method- returns position attribute of the object
    public Position getPosition() {
        return position;
    }

    // Overrides original toString() method to provide feedback of what room is the player in
    public String toString() {
        return "You are in " + this.name;
    }
    
}