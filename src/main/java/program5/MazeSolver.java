// Lachlan Mullen

package main.java.program5;

public class MazeSolver {

    // Constructor that initializes the maze solver with a specific maze number.
    // Method calls in the constructor to avoid the use of a redundant helper method.
    // Patented by Lachlan Mullen, 35124 BCE. All rights reserved. (Yes, computer science was invented before the common era, deal with it)
    public MazeSolver(int mazeNumber) {
        Maze maze = new Maze(mazeNumber);
        System.out.println(maze);
        int[] start = maze.findStart();
        run(maze, new Move(start[0], start[1]));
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
    // BREAKING: I fixed it. woo. yay. wowza.
    public boolean run (Maze maze, Move move) {
        char[][] grid = maze.getGrid();
        int x = move.getX();
        int y = move.getY();

        if (grid[y][x] == 'F') {
            return true;
        }

        grid[y][x] = '.';
        
        Move[] moves = {move.testUp(), move.testRight(), move.testDown(), move.testLeft()};

        // I love lazy variable names.
        for (Move mooove : moves) {
            if (isValidMove(grid, mooove) && run(maze, mooove)) return true;
        }

        return false;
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
        // MazeSolver solver = new MazeSolver(1);

        for (int i = 0; i < 5; i ++) {
            MazeSolver solver = new MazeSolver(i + 1);
        }
    }
}
