package org.uob.a1;
import java.util.Objects;

public class Position {

    public int x;
    public int y;

    // Constructor Class
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int xCoord() {
        return x;
    }

    public int yCoord() {
        return y;
    }

    // Override the object class 'equals' method for the Position class
    // This is to check if two positions are equal
    @Override
    public boolean equals(Object object) {
        // Check if both references point to same location
        if (this == object)
            return true;
        // If object is null, return false
        if (object == null)
            return false;
        // If classes of two objects are different, return false
        if (getClass() != object.getClass())
            return false;
        final Position pos = (Position) object;
        // Check if both x and y coordinates match
        return x == pos.xCoord() && y == pos.yCoord();
    }

    // Ensure Position objects have unique hash code
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

}