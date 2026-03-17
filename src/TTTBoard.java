public class TTTBoard {
    private String[][] board;

    public TTTBoard() {
        board = new String[3][3];
        resetBoard();
    }

    public void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = " ";
    }

    public boolean setMove(int r, int c, String player) {
        if (board[r][c].equals(" ")) {
            board[r][c] = player;
            return true;
        }
        return false;
    }

    public boolean isWin(String p) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(p) && board[i][1].equals(p) && board[i][2].equals(p)) return true;
            if (board[0][i].equals(p) && board[1][i].equals(p) && board[2][i].equals(p)) return true;
        }
        if (board[0][0].equals(p) && board[1][1].equals(p) && board[2][2].equals(p)) return true;
        if (board[0][2].equals(p) && board[1][1].equals(p) && board[2][0].equals(p)) return true;
        return false;
    }

    public boolean isTie() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j].equals(" ")) return false;
        return true;
    }
}