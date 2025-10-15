package org.uob.a1;

public class Score {

    private int startingScore; // Starting score at the start of the game
    private final int puzzleValue = 10; // Points scored for every puzzle solved
    private final int itemValue = 5; // Points scored for every item collected
    private int puzzleCount; // Keeps track of the number of puzzles solved
    private int itemCount; // Keeps track of number of items collected
    private int roomCount; // Keeps track of number of rooms visited 

    // Constructor Class
    public Score(int startingScore) {
        this.startingScore = 100;
        this.puzzleCount = 0;
        this.roomCount = 0;
        this.itemCount = 0;
    }

    // Increments numbe rof rooms visited every time the player visits a room
    public void visitRoom() {
        roomCount++;
    }

    // Increments number of puzzles solved every time the player solves a puzzle
    public void solvePuzzle() {
        puzzleCount++;
    }

    // Increments number of items collected every time the player collects an item
    public void itemAdded() {
        itemCount++;
    }

    // Calculates and returns the current score
    public double currentScore() {
        return startingScore - (roomCount) + (puzzleCount * puzzleValue) + (itemCount * itemValue);
    }

    public double getScore() {
        return currentScore();
    }
    
}