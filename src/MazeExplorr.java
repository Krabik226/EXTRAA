import java.util.Scanner;

public class MazeExplorr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 1, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 2, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        int row = 1;
        int col = 1;
        int moves = 0;
        boolean quit = false;

        System.out.println("Legend: # wall, . path, E exit, P player");

        while (maze[row][col] != 2 && !quit) {
            System.out.println();
            for (int r = 0; r < maze.length; r++) {
                for (int c = 0; c < maze[r].length; c++) {
                    if (r == row && c == col) {
                        System.out.print("P ");
                    } else if (maze[r][c] == 1) {
                        System.out.print("# ");
                    } else if (maze[r][c] == 2) {
                        System.out.print("E ");
                    } else {
                        System.out.print(". ");
                    }
                }
                System.out.println();
            }

            System.out.print("Move (up/down/left/right/quit): ");
            String cmd = sc.nextLine().trim().toLowerCase();

            int newRow = row;
            int newCol = col;

            if (cmd.equals("up")) {
                newRow--;
            } else if (cmd.equals("down")) {
                newRow++;
            } else if (cmd.equals("left")) {
                newCol--;
            } else if (cmd.equals("right")) {
                newCol++;
            } else if (cmd.equals("quit")) {
                quit = true;
                continue;
            } else {
                System.out.println("Invalid command.");
                continue;
            }

            if (newRow < 0 || newRow >= maze.length || newCol < 0 || newCol >= maze[0].length) {
                System.out.println("You cannot leave the maze.");
            } else if (maze[newRow][newCol] == 1) {
                System.out.println("There is a wall.");
            } else {
                row = newRow;
                col = newCol;
                moves++;
                System.out.println("Player moves one cell " + cmd + ".");
            }
        }

        if (quit) {
            System.out.println("You quit the game.");
        } else {
            System.out.println("You reached the exit!");
        }
        System.out.println("Successful moves: " + moves);
    }
}
