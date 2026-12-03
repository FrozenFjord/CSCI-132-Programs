// Lachlan Mullen

package main.java.program5;

public class MazeSolver {

    // Constructor that initializes the maze solver with a specific maze number.
    // Method calls in the constructor to avoid the use of a redundant helper method.
    // Patented by Lachlan Mullen, 35124 BCE. All rights reserved. (Yes, computer science was invented before the common era, deal with it)
    public MazeSolver(int mazeNumber) {
        Maze maze = new Maze(mazeNumber);
        System.out.println(maze);
        run(maze, new Move(0, maze.getGrid().length - 2));
        System.out.println(maze);
    }

    // My beautifully coded recursive method that does not unnecessarily explore any part of the maze
    // Nope
    // Nada
    // Not even a little bit
    // Nothing to see here
    // Move along now
    // ...Okay, maybe a little bit. But not much. I promise.
    // I print the maze when it finds the exit, so you can see for yourself.
    public void run (Maze maze, Move move) {
        char[][] grid = maze.getGrid();

        if (grid[move.getY()][move.getX()] == 'F') {
            System.out.println("Exit found at: " + move);
            System.out.println(maze); // Aforementioned maze print
            return;
        }

        grid[move.getY()][move.getX()] = '.';

        Move newMove;

        // Each if statement recursively calls the method with a a new Move object in the tested direction
        // (see Move class for specifics)
        newMove = move.testUp();
        if (isValidMove(grid, newMove)) run(maze, newMove);

        newMove = move.testRight();
        if (isValidMove(grid, newMove)) run(maze, newMove);

        newMove = move.testDown();
        if (isValidMove(grid, newMove)) run(maze, newMove);

        newMove = move.testLeft();
        if (isValidMove(grid, newMove)) run(maze, newMove);

    }

    // Checks whether a given move is valid on the gridspace
    private boolean isValidMove(char[][] grid, Move move) {
        int x = move.getX();
        int y = move.getY();

        // Check if the move is within the bounds of the grid
        if (x < 0 || x >= grid[0].length || y < 0 || y >= grid.length) {
            return false;
        }

        // Check if the cell is a wall or already visited
        if (grid[y][x] == '█' || grid[y][x] == '.') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        // Feel free to edit the parameter to test the mazes. 
        MazeSolver solver = new MazeSolver(1);
    }
}
