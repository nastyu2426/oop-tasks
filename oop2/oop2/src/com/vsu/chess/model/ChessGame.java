package com.vsu.chess.model;

public class ChessGame {
    private IBoard board;
    private Color current;
    private boolean gameOver;
    private String status;

    public ChessGame() {
        board = new Board();
        current = Color.WHITE;
        gameOver = false;
        status = "Ход: БЕЛЫЕ";
    }

    public IBoard getBoard() { return board; }
    public Color getCurrent() { return current; }
    public boolean isGameOver() { return gameOver; }
    public String getStatus() { return status; }

    public boolean makeMove(int fr, int fc, int tr, int tc) {
        IMovable piece = board.getPiece(fr, fc);
        if (piece == null || piece.getColor() != current) return false;
        IMovable target = board.getPiece(tr, tc);
        if (target != null && target.getColor() == current) return false;
        if (!piece.canMove(fr, fc, tr, tc, board)) return false;
        if (wouldBeInCheck(fr, fc, tr, tc, current)) return false;

        board.setPiece(tr, tc, piece);
        board.setPiece(fr, fc, null);
        piece.markMoved();

        if (piece instanceof Pawn && (tr == 0 || tr == 7)) {
            board.setPiece(tr, tc, PieceFactory.create('Q', piece.getColor()));
        }

        current = current.opposite();

        if (isCheckmate(current)) {
            gameOver = true;
            status = "МАТ! Победил: " + (current == Color.WHITE ? "ЧЁРНЫЕ" : "БЕЛЫЕ");
        } else if (isStalemate(current)) {
            gameOver = true;
            status = "ПАТ! Ничья.";
        } else if (isInCheck(current)) {
            status = "ШАХ " + (current == Color.WHITE ? "БЕЛЫМ" : "ЧЁРНЫМ") + "! Ход: " +
                    (current == Color.WHITE ? "БЕЛЫЕ" : "ЧЁРНЫЕ");
        } else {
            status = "Ход: " + (current == Color.WHITE ? "БЕЛЫЕ" : "ЧЁРНЫЕ");
        }
        return true;
    }

    private boolean wouldBeInCheck(int fr, int fc, int tr, int tc, Color color) {
        IMovable moving = board.getPiece(fr, fc);
        IMovable captured = board.getPiece(tr, tc);
        board.setPiece(tr, tc, moving);
        board.setPiece(fr, fc, null);
        boolean check = isInCheck(color);
        board.setPiece(fr, fc, moving);
        board.setPiece(tr, tc, captured);
        return check;
    }

    public boolean isInCheck(Color color) {
        int[] king = board.findKing(color);
        if (king == null) return true;
        Color enemy = color.opposite();
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++) {
                IMovable p = board.getPiece(r, c);
                if (p != null && p.getColor() == enemy &&
                        p.canMove(r, c, king[0], king[1], board)) return true;
            }
        return false;
    }

    public boolean isCheckmate(Color color) { return isInCheck(color) && !hasLegalMoves(color); }
    public boolean isStalemate(Color color) { return !isInCheck(color) && !hasLegalMoves(color); }

    private boolean hasLegalMoves(Color color) {
        for (int fr = 0; fr < 8; fr++)
            for (int fc = 0; fc < 8; fc++) {
                IMovable p = board.getPiece(fr, fc);
                if (p == null || p.getColor() != color) continue;
                for (int tr = 0; tr < 8; tr++)
                    for (int tc = 0; tc < 8; tc++) {
                        IMovable t = board.getPiece(tr, tc);
                        if (t != null && t.getColor() == color) continue;
                        if (p.canMove(fr, fc, tr, tc, board) &&
                                !wouldBeInCheck(fr, fc, tr, tc, color)) return true;
                    }
            }
        return false;
    }

    public void reset() {
        board = new Board();
        current = Color.WHITE;
        gameOver = false;
        status = "Ход: БЕЛЫЕ";
    }
}