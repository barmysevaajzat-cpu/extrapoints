import java.util.Scanner;

public class Battleship {
    public static void main(String[] args) {
        int size = 10;
        int totalShips = 3;
        char[][] playerboard = new char[size][size];
        char[][] computerboard = new char[size][size];
        initBoard(playerboard);
        initBoard(computerboard);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Battleship ");
        System.out.println("Place your " + totalShips + " single-cell ships (row and column 0-9):");
        int placedPlayerShips = 0;
        while (placedPlayerShips < totalShips) {
            printBoards(playerboard, computerboard);
            System.out.print("Enter row and column for ship #" + (placedPlayerShips + 1) + " (e.g. 2 4): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter two numbers (0-9)");
                scanner.next();
                continue;
            }
            int r = scanner.nextInt();
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter two numbers (0-9)");
                scanner.next();
                continue;
            }
            int c = scanner.nextInt();
            if (r < 0 || r >= size || c < 0 || c >= size) {
                System.out.println("Out of bounds! Coordinates must be between 0 and 9");
                continue;
            }
            if (playerboard[r][c] == 'S') {
                System.out.println("You already placed a ship there! Choose another cell");
                continue;
            }
            playerboard[r][c] = 'S';
            placedPlayerShips++;
        }
        int placedCompShips = 0;
        while (placedCompShips < totalShips) {
            int r = (int) (Math.random() * size);
            int c = (int) (Math.random() * size);
            if (computerboard[r][c] == '~') {
                computerboard[r][c] = 'S';
                placedCompShips++;
            }
        }
        int playershipsleft = totalShips;
        int computershipsleft = totalShips;
        int playervalidshots = 0;
        int computervalidshots = 0;
        System.out.println("\nAll ships placed! Battle starts!");
        while (playershipsleft > 0 && computershipsleft > 0) {
            printBoards(playerboard, computerboard);
            System.out.println("Remaining ships -> You: " + playershipsleft + " | Computer: " + computershipsleft);
            System.out.print("Your shot (row and column 0-9): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers 0-9 ");
                scanner.next();
                continue;
            }
            int r = scanner.nextInt();
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers 0-9 ");
                scanner.next();
                continue;
            }
            int c = scanner.nextInt();
            if (r < 0 || r >= size || c < 0 || c >= size) {
                System.out.println("Invalid coordinates! Must be 0-9. Try again ");
                continue;
            }
            if (computerboard[r][c] == 'X' || computerboard[r][c] == 'o') {
                System.out.println("You already shot at ("+ r + ", " + c + ")! Try again without losing a turn ");
                continue;
            }
            playervalidshots++;
            if (computerboard[r][c] == 'S') {
                computerboard[r][c] = 'X';
                computershipsleft--;
                System.out.println("Hit!");
            } else {
                computerboard[r][c] = 'o';
                System.out.println("Miss.");
            }
            if (computershipsleft == 0) {
                break;
            }
            int compR, compC;
            while (true) {
                compR = (int) (Math.random() * size);
                compC = (int) (Math.random() * size);
                if (playerboard[compR][compC] != 'X' && playerboard[compR][compC] != 'o') {
                    break;
                }
            }
            computervalidshots++;
            System.out.println("Computer shot: row "+ compR + ", column "+ compC);
            if (playerboard[compR][compC] == 'S') {
                playerboard[compR][compC] = 'X';
                playershipsleft--;
                System.out.println("Computer Hit!");
            } else {
                playerboard[compR][compC] = 'o';
                System.out.println("Computer Miss ");
            }
            System.out.println();
        }
        printBoards(playerboard, computerboard);
        System.out.println();
        if (computershipsleft == 0) {
            System.out.println("CONGRATULATIONS! YOU WON!");
            System.out.println("Your valid shots: "+ playervalidshots);
        } else {
            System.out.println("GAME OVER! COMPUTER WON!");
            System.out.println("Computer valid shots: "+ computervalidshots);
        }
    }
    private static void initBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '~';
            }
        }
    }
    private static void printBoards(char[][] playerboard, char[][] computerboard) {
        System.out.println("\n     YOUR BOARD                 COMPUTER BOARD");
        System.out.println("  0 1 2 3 4 5 6 7 8 9        0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < playerboard.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < playerboard[i].length; j++) {
                System.out.print(playerboard[i][j] + " ");
            }
            System.out.print("     ");
            System.out.print(i + " ");
            for (int j = 0; j < computerboard[i].length; j++) {
                char cell = computerboard[i][j];
                if (cell == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(cell + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}