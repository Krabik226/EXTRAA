import java.util.Random;
import java.util.Scanner;

public class Battleship {
    static Scanner sc = new Scanner(System.in);

    static int readNumber(String text) {
        while (true) {
            System.out.print(text);
            String s = sc.nextLine().trim();
            if (s.length() == 1 && s.charAt(0) >= '0' && s.charAt(0) <= '9') {
                return s.charAt(0) - '0';
            }
            System.out.println("Enter a number from 0 to 9.");
        }
    }

    static void printBoard(char[][] board, boolean hide) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int r = 0; r < 10; r++) {
            System.out.print(r + " ");
            for (int c = 0; c < 10; c++) {
                if (hide && board[r][c] == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(board[r][c] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Random rand = new Random();
        char[][] player = new char[10][10];
        char[][] computer = new char[10][10];

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                player[r][c] = '~';
                computer[r][c] = '~';
            }
        }

        int placed = 0;
        while (placed < 3) {
            System.out.println("Place ship " + (placed + 1));
            int r = readNumber("Row: ");
            int c = readNumber("Column: ");
            if (player[r][c] == 'S') {
                System.out.println("You already have a ship there.");
            } else {
                player[r][c] = 'S';
                placed++;
            }
        }

        placed = 0;
        while (placed < 3) {
            int r = rand.nextInt(10);
            int c = rand.nextInt(10);
            if (computer[r][c] != 'S') {
                computer[r][c] = 'S';
                placed++;
            }
        }

        int playerLeft = 3;
        int computerLeft = 3;
        int playerShots = 0;
        int computerShots = 0;

        while (playerLeft > 0 && computerLeft > 0) {
            System.out.println("\nComputer board:");
            printBoard(computer, true);
            System.out.println("\nYour board:");
            printBoard(player, false);

            int r, c;
            while (true) {
                r = readNumber("Your shot - row: ");
                c = readNumber("Your shot - column: ");
                if (computer[r][c] == 'X' || computer[r][c] == 'o') {
                    System.out.println("You already shot there.");
                } else {
                    break;
                }
            }
            playerShots++;
            if (computer[r][c] == 'S') {
                computer[r][c] = 'X';
                computerLeft--;
                System.out.println("Hit!");
            } else {
                computer[r][c] = 'o';
                System.out.println("Miss.");
            }
            if (computerLeft == 0) {
                break;
            }

            do {
                r = rand.nextInt(10);
                c = rand.nextInt(10);
            } while (player[r][c] == 'X' || player[r][c] == 'o');
            computerShots++;
            System.out.println("Computer shot: row " + r + ", column " + c);
            if (player[r][c] == 'S') {
                player[r][c] = 'X';
                playerLeft--;
                System.out.println("Hit!");
            } else {
                player[r][c] = 'o';
                System.out.println("Miss.");
            }
        }

        if (computerLeft == 0) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
        System.out.println("Your valid shots: " + playerShots);
        System.out.println("Computer valid shots: " + computerShots);
    }
}
