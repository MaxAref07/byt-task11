package ex6;

public class TicTacToe {
    private static final char EMPTY = '-';
    private static final int NO_MOVE = -1;
    private static final int BOARD_SIZE = 9;
    private static final int[][] WINNING_LINES = {
            { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
            { 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
            { 0, 4, 8 }, { 2, 4, 6 }
    };

    private final String board;

    public TicTacToe(String board) {
        this.board = board;
    }

    public int suggestMove(char player) {
        int winningMove = findWinningMove(player);
        if (winningMove != NO_MOVE) {
            return winningMove;
        }
        return findFirstEmptyPosition();
    }

    public TicTacToe makeMove(int position, char player) {
        StringBuilder updated = new StringBuilder(board);
        updated.setCharAt(position, player);
        return new TicTacToe(updated.toString());
    }

    public char winner() {
        for (int[] line : WINNING_LINES) {
            if (isWinningLine(line[0], line[1], line[2])) {
                return board.charAt(line[0]);
            }
        }
        return EMPTY;
    }

    private int findWinningMove(char player) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (isEmpty(i) && makeMove(i, player).winner() == player) {
                return i;
            }
        }
        return NO_MOVE;
    }

    private int findFirstEmptyPosition() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (isEmpty(i)) {
                return i;
            }
        }
        return NO_MOVE;
    }

    private boolean isEmpty(int position) {
        return board.charAt(position) == EMPTY;
    }

    private boolean isWinningLine(int a, int b, int c) {
        char first = board.charAt(a);
        return first != EMPTY
                && board.charAt(b) == first
                && board.charAt(c) == first;
    }
}
