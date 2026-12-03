// Lachlan Mullen

package main.java.program5;

import java.util.Scanner;

import java.io.File;
import java.io.FileNotFoundException;

// A class to represent a maze loaded from a text file. The maze is stored as a 2D array of chars.
public class Maze {
    private char[][] grid;

    public Maze(int mazeNumber) {
        this.grid = null;
        loadMazeFromFile(mazeNumber);
    }

    // A method that loads a maze from the "Mazes" folder based on the class' mazeNumber parameter. 
    // It reads the maze file, counts the number of rows and columns, and populates the grid array with the maze layout.
    // The maze file is expected to be in the format "Mazes/mazeX.txt", where X is the maze number, so those super secret maze files will need to be in that format
    // Sorry for the inconvenience, but I don't make the rules. (Don't think too hard about that one because I definitely do)
    private void loadMazeFromFile(int mazeNumber) {
        String filename = "Mazes/maze" + mazeNumber + ".txt";
        int col = 0;
        int rows = 0;

        // First pass to determine the number of rows and columns in the maze file
        // I know what your thinking.
        // "Why not just read the file once and populate the grid in one go?"
        // ...
        // ...
        // ...
        // ...Why didn't I think of that at the start?
        // I'm so qualified to be enrolled at this institute of higher education
        try {
            Scanner scanner = new Scanner(new File (filename));
            while (scanner.hasNextLine()) {
                rows++;
                String line = scanner.nextLine();
                
                if (rows == 1) {
                    col = line.length();
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error: Maze file not found: " + filename);
        }

        // Second pass to populate the grid array with the maze layout, as well as the number of rows and columns in the maze file
        try {
            Scanner scanner = new Scanner(new File(filename));

            if (grid == null) {
                grid = new char[rows][col];
            }

            for (int i = 0; i < rows; i++) {
                String line = scanner.nextLine();
                grid[i] = line.toCharArray();
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error: Maze file not found: " + filename);
        }
        
        
    }

    // O(n^2)! Ewwwwww!
    public int[] findStart() {
        int[] start = new int[2];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 'S') {
                    start[0] = j;
                    start[1] = i;
                }
            }
        }
        return start;
    }

    // A simple accessor method
    public char[][] getGrid() {
        return grid;
    }

    // The best toString method AI ever gave me. 
    // Without it, I wouldn't have realized I need to use a Stringbuilder to see the walls of the maze. (Vaguely important)
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (char[] row : grid) {
            for (char cell : row) {
                sb.append(cell);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
