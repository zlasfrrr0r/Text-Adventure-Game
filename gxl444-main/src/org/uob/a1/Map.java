package org.uob.a1;

public class Map {

    private int width;
    private int height;
    final private char empty = '.'; // Empty spaces
    private String[][] theMap; // 2D array to make the map

    // Constructor Class
    public Map(int width, int height) {
        this.width = width;
        this.height= height;
        this.theMap = new String[width][height];
        
        for (int i = 0; i< width; i++) {
            for (int j = 0; j< height; j++) {
                theMap[i][j] = String.valueOf(empty); // Fill the map with empty spaces
            }
        }
    }

    // Places a room symbol at specific position
    public void placeRoom(Position pos, char symbol) {
        theMap[pos.xCoord()][pos.yCoord()] = String.valueOf(symbol);
    }

    // Places a player symbol at specific position
    public void placePlayer(Position playerPosition, char playerSymbol) {
        theMap[playerPosition.xCoord()][playerPosition.yCoord()] = String.valueOf(playerSymbol);
    }

    // String representation of the Map (player command)
    public String display() {
        
        String gameMap = ""; // Initialize an empty string

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                gameMap += theMap[i][j]; // Append each position in the map to the String
            }
            gameMap += "\n"; // Add new line at each row
        }
        return gameMap; // Return finalized string
    }
    
}