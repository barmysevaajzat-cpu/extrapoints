import java.util.Scanner;

public class part3 {
    public static void main(String[] args) {
        int[][] maze = {
                {1, 1, 1, 1, 1, 1},
                {1, 0, 0, 2, 0, 1},
                {1, 0, 0, 0, 0, 1},
                {1, 0, 0, 0, 0, 1},
                {1, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1}
        };
        int playerrow = 4;
        int playercol = 2;
        int movecount = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Maze Explorer");
        System.out.println("Legend: # wall, . path, E exit, P player");
        while (true) {
            printMaze(maze,playerrow,playercol);
            System.out.print("Move (up/down/left/right/exit): ");
            String command = scanner.nextLine().trim().toLowerCase();
            if (command.equals("exit")) {
                System.out.println("Game exited. Total successful moves: " + movecount);
                break;
            }
            int nextRow = playerrow;
            int nextCol = playercol;

            if (command.equals("up")) {
                nextRow--;
            } else if (command.equals("down")) {
                nextRow++;
            } else if (command.equals("left")) {
                nextCol--;
            } else if (command.equals("right")) {
                nextCol++;
            } else {
                System.out.println("Invalid command! Please enter up, down, left, right, or exit.");
                continue;
            }
            if (nextRow < 0 || nextRow >= maze.length || nextCol < 0 || nextCol >= maze[0].length) {
                System.out.println("Cannot move outside the maze! Position and moves unchanged.");
                continue;
            }

            if (maze[nextRow][nextCol] == 1) {
                System.out.println("Blocked by a wall! Position and moves unchanged.");
                continue;
            }
            playerrow = nextRow;
            playercol = nextCol;
            movecount++;
            System.out.println("Player moves one cell "+ command);
            if (maze[playerrow][playercol] == 2) {
                printMaze(maze, playerrow, playercol);
                System.out.println("Congratulations! You reached the exit!");
                System.out.println("Total successful moves: "+ movecount);
                break;
            }
        }
    }
    private static void printMaze(int[][] maze, int playerrow, int playercol) {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (i == playerrow && j == playercol) {
                    System.out.print("P ");
                } else if (maze[i][j] == 1) {
                    System.out.print("# ");
                } else if (maze[i][j] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}