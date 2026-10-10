import java.util.Arrays;
import java.util.Scanner;

public class TicTacToe {
    //    this method prints board
    static void printBoard(char board[][]) {
        System.out.println("Board is here: ");
        for (int i = 0; i < 3; i++) {

            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }

    //    check winner method
    static boolean checkWinner(char[][] board) {

        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                    board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2]) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' &&
                    board[0][j] == board[1][j] &&
                    board[1][j] == board[2][j]) {
                return true;
            }
        }

        // Check main diagonal
        if (board[0][0] != ' ' &&
                board[0][0] == board[1][1] &&
                board[1][1] == board[2][2]) {
            return true;
        }

        // Check other diagonal
        if (board[0][2] != ' ' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0]) {
            return true;
        }

        return false;
    }

    //    check draw method
    static boolean checkDraw(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    //    main method
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        char board[][] = new char[3][3];

//        initialising the board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
//        print board calls
        printBoard(board);

//        creating variables
        char currentPlayer = 'O';
        int row;
        int cols;
        int position;

//      take player input
        for (int move = 1; move <= 9; move++) {
            if (move % 2 == 0) {
                currentPlayer = 'O';
            } else {
                currentPlayer = 'X';
            }

            boolean validMove = false;
//            it repeats the current loop until the user give correct input
            while (!validMove) {
                System.out.println("-------------------------------------");
                System.out.println();
                System.out.println("player " + currentPlayer + " move");
                System.out.print("Enter position from 1-9: ");
                position = sc.nextInt();
                if (position < 1 || position > 9) {
                    System.out.println("Invalid input !! try again");
                    continue;
                }
                position = position - 1;
                row = position / 3;
                cols = position % 3;

                if (board[row][cols] == ' ') {
                    board[row][cols] = currentPlayer;
                    validMove = true;
                }
                else {
                    System.out.println("Position already occupied!! try again.");
                }
            }
            printBoard(board);


//           checkWinner calls
            if (checkWinner(board)) {
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }
//            check Draw calls
            if (checkDraw(board)) {
                System.out.println("It's a draw !! ");
                break;
            }
        }
    }
}
