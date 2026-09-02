import java.util.Scanner;
public class TicTacToe {
    public static void main(String[] args) {
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        Scanner scnr = new Scanner(System.in);
        char player = 'X';

        while(!isBoardFull(board)) {
            boolean result = false;
            do {
                System.out.println("Enter row (1-3): ");
                int row = scnr.nextInt() - 1;
                System.out.println("Enter column (1-3): ");
                int col = scnr.nextInt() - 1;

                result = makeMove(board, row, col, player);
            } while(!result);

            if(player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }

            printBoard(board);
        }
    }

    public static boolean isBoardFull(char[][] board) {
        for(char[] row : board) {
            for(char cell : row) {
                if(cell == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean makeMove(char[][] board, int row, int col, char player) {
        // Check if the row is valid; if not, don't make a move
        if(row < 0 || row > 2) {
            System.out.println("Row " + (row+1) + " not valid");
            return false;
        }
        // Check if the col is valid; if not, don't make a move
        if(col < 0 || col > 2) {
            System.out.println("Column " + (col+1) + " not valid");
            return false;
        }
        // Check if the spot is empty; if not, don't mave a move
        if(board[row][col] != ' ') {
            System.out.println("Spot not empty!");
            return false;
        }
        board[row][col] = player;
        return true;
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------");
        for(char[] row : board) {
            System.out.print("|");
            for(char element : row) {
                System.out.print(element + "|");
            }
            System.out.println();
            System.out.println("-------");
        }
    }
}