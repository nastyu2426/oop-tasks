package com.vsu.chess.model;

public class Board implements IBoard {
    private final IMovable[][] squares = new IMovable[8][8];

    public Board() { setup(); }

    private void setup() {
        char[] back = {'R','N','B','Q','K','B','N','R'};
        for (int c = 0; c < 8; c++) {
            squares[0][c] = PieceFactory.create(back[c], Color.BLACK);
            squares[1][c] = PieceFactory.create('P', Color.BLACK);
            squares[6][c] = PieceFactory.create('P', Color.WHITE);
            squares[7][c] = PieceFactory.create(back[c], Color.WHITE);
        }
    }

    @Override public IMovable getPiece(int r, int c) {
        return (r<0||r>7||c<0||c>7) ? null : squares[r][c];
    }
    @Override public void setPiece(int r, int c, IMovable p) { squares[r][c] = p; }
    @Override public IMovable removePiece(int r, int c) {
        IMovable p = squares[r][c]; squares[r][c] = null; return p;
    }

    @Override
    public boolean isClearPath(int fr, int fc, int tr, int tc) {
        int dr = Integer.compare(tr, fr), dc = Integer.compare(tc, fc);
        int r = fr + dr, c = fc + dc;
        while (r != tr || c != tc) {
            if (squares[r][c] != null) return false;
            r += dr; c += dc;
        }
        return true;
    }

    @Override
    public int[] findKing(Color color) {
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++) {
                IMovable p = squares[r][c];
                if (p instanceof King && p.getColor() == color) return new int[]{r,c};
            }
        return null;
    }
}
