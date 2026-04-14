import java.util.Scanner;
public class TicTacToe {
    static Scanner in = new Scanner(System.in);
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String board[][] = new String[ROW][COL];
    static int rowMove = 0;
    static int colMove = 0;
    static int rowCounter;
    static int colCounter;
    static int diagCounter;
    static int xCounter;
    static int oCounter;
    static int tieCounter;
    static int nullCounter;
    static String turn;
    static boolean playAgain;
    public static void main(String[] args) {
        do {
            clearBoard();
            System.out.print("\n");
            display();
            turn = "X";
            do {
                do {
                    rowMove = SafeInput.getRangedInt(in, "Player " + turn + ", enter the row of move", 1, ROW) - 1;
                    colMove = SafeInput.getRangedInt(in, "Enter the column of your move", 1, COL) - 1;
                    if (!isValidMove(rowMove, colMove)) {
                        System.out.println("\nInvalid move, space is already taken.");
                    }
                } while (!isValidMove(rowMove, colMove));
                board[rowMove][colMove] = "X";
                turn = "O";
                System.out.print("\n");
                display();
                if (isWin("X")) {
                    System.out.print("\nPlayer X wins!");
                    playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
                }
                else if (isTie()) {
                    System.out.print("\nIt's a tie!");
                    playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
                }
                else if (!(isWin("X") || isTie())) {
                    do {
                        rowMove = SafeInput.getRangedInt(in, "Player " + turn + ", enter the row of move", 1, ROW) - 1;
                        colMove = SafeInput.getRangedInt(in, "Enter the column of your move", 1, COL) - 1;
                        if (!isValidMove(rowMove, colMove)) {
                            System.out.println("\nInvalid move, space is already taken.");
                        }
                    } while (!isValidMove(rowMove, colMove));
                    board[rowMove][colMove] = "O";
                    turn = "X";
                    System.out.print("\n");
                    display();
                    if (isWin("O")) {
                        System.out.print("\nPlayer O wins!");
                        playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
                    }
                    else if (isTie()) {
                        System.out.print("\nIt's a tie!");
                        playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
                    }
                }
            } while (!(isWin("X") || isWin("O") || isTie()));
        } while (playAgain);
    }

    private static void clearBoard() {
        for (int i = 0; i < COL; i++) {
            for (int j = 0; j < ROW; j++) {
                board[i][j] = "-";
            }
        }
    }

    private static void display() {
        for (int i = 0; i < COL; i++) {
            for (int j = 0; j < ROW; j++) {
                System.out.print(board[i][j] + "  ");
            }
            System.out.println();
        }
    }

    private static boolean isValidMove(int row, int col) {
        if (board[row][col].equals("-")) {
            return true;
        }
        else {
            return false;
        }
    }

    private static boolean isWin(String player) {
        if(isRowWin(player) || isColWin(player) || isDiagonalWin(player)) {
            return true;
        }
        else {
            return false;
        }
    }
    private static boolean isRowWin(String player) {
        for(int i = 0; i < ROW; i++) {
            rowCounter = 0;
            for (int j = 0; j < COL; j++){
                if (board[i][j].equals(player)) {
                    rowCounter++;
                }
            }
            if (rowCounter == 3) {
                return true;
            }
        }
        return false;
    }
    private static boolean isColWin(String player) {
        for(int i = 0; i < COL; i++) {
            colCounter = 0;
            for (int j = 0; j < ROW; j++){
                if (board[j][i].equals(player)) {
                    colCounter++;
                }
            }
            if (colCounter == 3) {
                return true;
            }
        }
        return false;
    }
    private static boolean isDiagonalWin(String player) {
        diagCounter = 0;
        for(int i = 0; i < ROW; i++) {
            if (board[i][i].equals(player)) {
                diagCounter++;
            }
        }
        if (diagCounter == 3) {
            return true;
        }
        diagCounter = 0;
        for(int i = 0; i < ROW; i++) {
            if (board[i][2-i].equals(player)) {
                diagCounter++;
            }
        }
        if (diagCounter == 3) {
            return true;
        }
        else {
            return false;
        }
    }
    private static boolean isTie() {
        tieCounter = 0;
        for(int i = 0; i < ROW; i++) {
            xCounter = 0;
            oCounter = 0;
            for (int j = 0; j < COL; j++) {
                if (board[i][j].equals("X")) {
                    xCounter++;
                }
                if (board[i][j].equals("O")) {
                    oCounter++;
                }
            }
            if (xCounter > 0 && oCounter > 0) {
                tieCounter++;
            }
        }
        for(int i = 0; i < COL; i++) {
            xCounter = 0;
            oCounter = 0;
            for (int j = 0; j < ROW; j++) {
                if (board[j][i].equals("X")) {
                    xCounter++;
                }
                if (board[j][i].equals("O")) {
                    oCounter++;
                }
            }
            if (xCounter > 0 && oCounter > 0) {
                tieCounter++;
            }
        }
        xCounter = 0;
        oCounter = 0;
        for(int i = 0; i < ROW; i++) {
            if (board[i][i].equals("X")) {
                xCounter++;
            }
            if (board[i][i].equals("O")) {
                oCounter++;
            }
        }
        if (xCounter > 0 && oCounter > 0) {
            tieCounter++;
        }
        xCounter = 0;
        oCounter = 0;
        for(int i = 0; i < ROW; i++) {
            if (board[i][2 - i].equals("X")) {
                xCounter++;
            }
            if (board[i][2 - i].equals("O")) {
                oCounter++;
            }
        }
        if (xCounter > 0 && oCounter > 0) {
            tieCounter++;
        }
        if (tieCounter == 8) {
            return true;
        }
        nullCounter = 0;
        for(int i = 0; i < ROW; i++) {
            for (int j = 0; j < COL; j++) {
                if (board[i][j].equals("-")) {
                    nullCounter++;
                }
            }
        }
        if (nullCounter == 0) {
            return true;
        }
        return false;
    }
}