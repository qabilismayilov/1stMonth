package x0task;

import java.util.Scanner;

public class TicTactoe {

    static char[] b1 = new char[]{' ', ' ', ' '};
    static char[] b2 = new char[]{' ', ' ', ' '};
    static char[] b3 = new char[]{' ', ' ', ' '};

    static char[][] board = new char[][]{b1, b2, b3};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char CurrentPlayer = 'X';

        while (true) {
            printBoard(board);
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            if (x < 0 || x > 2 || y < 0 || y > 2) {
                System.out.println("Invalid coordinates. Try again.");
                continue;
            }

            if (board[x][y] != ' ') {
                System.out.println("Cell already taken. Try again.");
                continue;
            }

            mark(CurrentPlayer, x, y);

            if (checkwin(CurrentPlayer)) {
                printBoard(board);
                System.out.println("Player " + CurrentPlayer + " wins!");
                break;
            }

            if (isBoardFull()) {
                printBoard(board);
                System.out.println("It's a draw!");
                break;
            }

            CurrentPlayer = (CurrentPlayer == 'X') ? 'O' : 'X';

        }
        scanner.close();
    }

    public static void mark(char mark, int x, int y) {
        board[x][y] = mark;
    }

    private static boolean checkwin(char player) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                    board[i][1] == player &&
                    board[i][2] == player) {
                return true;
            }
        }
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player &&
                    board[1][j] == player &&
                    board[2][j] == player) {
                return true;

            }
        }
        if (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player) {
            return true;
        }
        else return false;
    }

    private static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }


    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return  true; }
}