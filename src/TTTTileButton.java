import javax.swing.JButton;

public class TTTTileButton extends JButton {
    private int row;
    private int col;

    public TTTTileButton(int row, int col) {
        this.row = row;
        this.col = col;
        this.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 40));
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
}