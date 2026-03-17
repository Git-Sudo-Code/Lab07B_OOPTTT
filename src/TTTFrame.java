import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TTTFrame extends JFrame implements ActionListener {
    private TTTBoard board;
    private TTTTileButton[][] buttons = new TTTTileButton[3][3];
    private String currentPlayer = "X";
    private JPanel boardPanel;
    private JButton quitButton;

    public TTTFrame() {
        board = new TTTBoard();
        setTitle("OOP Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3));

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = new TTTTileButton(row, col);
                buttons[row][col].addActionListener(this);
                boardPanel.add(buttons[row][col]);
            }
        }

        quitButton = new JButton("Quit");
        quitButton.addActionListener(e -> System.exit(0));

        add(boardPanel, BorderLayout.CENTER);
        add(quitButton, BorderLayout.SOUTH);

        setSize(500, 500);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        TTTTileButton clicked = (TTTTileButton) e.getSource();
        int row = clicked.getRow();
        int col = clicked.getCol();

        if (board.setMove(row, col, currentPlayer)) {
            clicked.setText(currentPlayer);

            if (board.isWin(currentPlayer)) {
                JOptionPane.showMessageDialog(this, "Player " + currentPlayer + " wins!");
                resetGame();
            } else if (board.isTie()) {
                JOptionPane.showMessageDialog(this, "It's a tie!");
                resetGame();
            } else {
                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Move!");
        }
    }

    private void resetGame() {
        board.resetBoard();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText(" ");
            }
        }
        currentPlayer = "X";
    }

    public static void main(String[] args) {
        new TTTFrame();
    }
}