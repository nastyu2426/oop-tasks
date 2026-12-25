package com.vsu.chess.controller;

import com.vsu.chess.model.*;
import com.vsu.chess.view.ChessBoardView;
import com.vsu.chess.view.SquarePanel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class ChessController extends MouseAdapter {
    private final ChessGame game;
    private ChessBoardView view;
    private int selectedRow = -1, selectedCol = -1;

    public ChessController(ChessGame game) {
        this.game = game;
    }

    public void setView(ChessBoardView view) {
        this.view = view;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        SquarePanel sq = (SquarePanel) e.getSource();
        int r = sq.getRow();
        int c = sq.getCol();
        System.out.println("Клик: row=" + r + " col=" + c + " gameOver=" + game.isGameOver());

        if (game.isGameOver()) return;

        IMovable piece = game.getBoard().getPiece(r, c);

        if (selectedRow != -1) {
            System.out.println("Попытка хода: " + selectedRow + "," + selectedCol + " -> " + r + "," + c);
            if (game.makeMove(selectedRow, selectedCol, r, c)) {
                System.out.println("Ход успешен!");
                selectedRow = -1;
                selectedCol = -1;
                view.clearHighlights();
                view.updateBoard();
                return;
            }
            if (piece != null && piece.getColor() == game.getCurrent()) {
                selectedRow = r;
                selectedCol = c;
                view.clearHighlights();
                view.highlightMoves(getLegalMoves(r, c));
                return;
            }
            selectedRow = -1;
            selectedCol = -1;
            view.clearHighlights();
            return;
        }

        if (piece != null && piece.getColor() == game.getCurrent()) {
            selectedRow = r;
            selectedCol = c;
            view.highlightMoves(getLegalMoves(r, c));
        }
    }

    private List<int[]> getLegalMoves(int fr, int fc) {
        List<int[]> moves = new ArrayList<>();
        IMovable p = game.getBoard().getPiece(fr, fc);
        if (p == null) return moves;
        for (int tr = 0; tr < 8; tr++) {
            for (int tc = 0; tc < 8; tc++) {
                IMovable t = game.getBoard().getPiece(tr, tc);
                if (t != null && t.getColor() == p.getColor()) continue;
                if (p.canMove(fr, fc, tr, tc, game.getBoard()) &&
                        !wouldBeInCheck(fr, fc, tr, tc, p.getColor())) {
                    moves.add(new int[]{tr, tc});
                }
            }
        }
        return moves;
    }

    private boolean wouldBeInCheck(int fr, int fc, int tr, int tc, Color color) {
        IBoard b = game.getBoard();
        IMovable moving = b.getPiece(fr, fc);
        IMovable captured = b.getPiece(tr, tc);
        b.setPiece(tr, tc, moving);
        b.setPiece(fr, fc, null);
        boolean check = game.isInCheck(color);
        b.setPiece(fr, fc, moving);
        b.setPiece(tr, tc, captured);
        return check;
    }
}