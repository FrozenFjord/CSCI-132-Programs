// Lachlan Mullen

package main.java.program5;

// A helper class to store a position in the maze and provide methods to test moves in different directions.
public class Move {

    private int x, y; // The x and y coordinates of the move.

    public Move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // Methods to test moves in different directions without modifying the current move.
    // Each returns a new move object with the updated coordinates to prevent that memory override mumbo jumbo
    public Move testUp() {
        return new Move(x, y - 1);
    }
    public Move testDown() {
        return new Move(x, y + 1);
    }
    public Move testLeft() {
        return new Move(x - 1, y);
    }
    public Move testRight() {
        return new Move(x + 1, y);
    }

    // I used this sometimes, ig
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
