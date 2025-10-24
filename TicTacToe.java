import java.util.Scanner;

public class TicTacToe {
    private static char[] board = { ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ' };
    private static int player = 1;
    private static final int WIN = 1;
    private static final int DRAW = -1;
    private static final int RUNNING = 0;
    private static int Game = RUNNING;
    private static char Mark = 'X';
    private static String player1, player2;

    public static void clearScreen() {
        // No simple cross-platform way in Java, so just print newlines
        for (int i = 0; i < 30; i++) System.out.println();
    }

    public static void drawBoard() {
        System.out.println(" " + board[1] + " | " + board[2] + " | " + board[3]);
        System.out.println("---|---|---");
        System.out.println(" " + board[4] + " | " + board[5] + " | " + board[6]);
        System.out.println("---|---|---");
        System.out.println(" " + board[7] + " | " + board[8] + " | " + board[9]);
    }

    public static boolean checkPosition(int x) {
        return board[x] == ' ';
    }

    public static void checkWin() {
        int[][] winCombinations = {
            {1,2,3},{4,5,6},{7,8,9},
            {1,4,7},{2,5,8},{3,6,9},
            {1,5,9},{3,5,7}
        };
        for (int[] combo : winCombinations) {
            if (board[combo[0]] == board[combo[1]] && board[combo[1]] == board[combo[2]] && board[combo[0]] != ' ') {
                Game = WIN;
                return;
            }
        }
        boolean allFilled = true;
        for (int i = 1; i <= 9; i++) {
            if (board[i] == ' ') {
                allFilled = false;
                break;
            }
        }
        if (allFilled)
            Game = DRAW;
        else
            Game = RUNNING;
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.println("-------- Welcome to TIC TAC TOE Game --------\n");
        System.out.print("Enter name of Player 1 -> ");
        player1 = sc.nextLine();
        System.out.print("Enter name of Player 2 -> ");
        player2 = sc.nextLine();
        System.out.print("\nPlease Wait...");
        Thread.sleep(2000);

        while (Game == RUNNING) {
            clearScreen();
            drawBoard();
            if (player % 2 != 0) {
                System.out.println("\n" + player1 + "'s turn (X)");
                Mark = 'X';
            } else {
                System.out.println("\n" + player2 + "'s turn (O)");
                Mark = 'O';
            }
            System.out.print("Enter the position [1-9] where you want to mark: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                if (choice < 1 || choice > 9) {
                    System.out.println("Invalid position! Choose between 1 and 9.");
                    Thread.sleep(1000);
                    continue;
                }
                if (checkPosition(choice)) {
                    board[choice] = Mark;
                    player += 1;
                    checkWin();
                } else {
                    System.out.println("That position is already taken! Try again.");
                    Thread.sleep(1000);
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                Thread.sleep(1000);
            }
        }

        clearScreen();
        drawBoard();
        System.out.println();
        if (Game == DRAW) {
            System.out.println("It's a Draw! 🤝");
        } else if (Game == WIN) {
            player -= 1;
            if (player % 2 != 0)
                System.out.println("🏆 " + player1 + " Wins! Congratulations!");
            else
                System.out.println("🏆 " + player2 + " Wins! Congratulations!");
        }
        sc.close();
    }
}
