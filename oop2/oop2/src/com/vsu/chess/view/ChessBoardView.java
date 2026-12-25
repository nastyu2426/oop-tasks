package com.vsu.chess.view;

import com.vsu.chess.controller.ChessController;
import com.vsu.chess.model.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ChessBoardView extends JFrame {
    private final ChessGame game;
    private ChessController controller;
    private final SquarePanel[][] squares = new SquarePanel[8][8];
    private final JLabel statusLabel;

    public ChessBoardView(ChessGame game, ChessController controller) {
        this.game = game;
        this.controller = controller;
        setTitle("Шахматы — Java OOP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                boolean light = (r + c) % 2 == 0;
                SquarePanel sq = new SquarePanel(r, c, light);
                sq.addMouseListener(controller);
                squares[r][c] = sq;
                boardPanel.add(sq);
            }
        }

        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        statusLabel = new JLabel(game.getStatus());
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        side.add(statusLabel);
        side.add(Box.createVerticalStrut(20));

        JButton newGameBtn = new JButton("Новая игра");
        newGameBtn.addActionListener(e -> {
            game.reset();
            updateBoard();
        });
        side.add(newGameBtn);

        JPanel main = new JPanel(new BorderLayout());
        main.add(boardPanel, BorderLayout.CENTER);
        main.add(side, BorderLayout.EAST);

        setContentPane(main);
        pack();
        setLocationRelativeTo(null);
        updateBoard();
    }

    public void setController(ChessController controller) {
        this.controller = controller;
    }

    public void updateBoard() {
        IBoard board = game.getBoard();
        int[] kingInCheck = null;
        if (game.isInCheck(game.getCurrent())) {
            kingInCheck = board.findKing(game.getCurrent());
        }
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                IMovable p = board.getPiece(r, c);
                squares[r][c].setPiece(p);
                squares[r][c].setHighlighted(false);
                squares[r][c].setInCheck(kingInCheck != null &&
                        kingInCheck[0] == r && kingInCheck[1] == c);
            }
        }
        statusLabel.setText(game.getStatus());
        repaint();
    }

    public void highlightMoves(List<int[]> moves) {
        for (int[] m : moves) squares[m[0]][m[1]].setHighlighted(true);
        repaint();
    }

    public void clearHighlights() {
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                squares[r][c].setHighlighted(false);
        repaint();
    }

    public SquarePanel getSquare(int r, int c) { return squares[r][c]; }
}