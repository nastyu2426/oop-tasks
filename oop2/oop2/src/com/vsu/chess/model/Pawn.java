package com.vsu.chess.model;

public class Pawn extends AbstractPiece {
    public Pawn(Color c) { super(c); }
    @Override public char getUnicodeSymbol() { return getColor() == Color.WHITE ? '\u2659' : '\u265F'; }
    @Override
    public boolean canMove(int fr, int fc, int tr, int tc, IBoard b) {
        int dir = getColor() == Color.WHITE ? -1 : 1;
        int start = getColor() == Color.WHITE ? 6 : 1;
        int dr = tr - fr, dc = tc - fc;
        if (dc == 0 && dr == dir && b.getPiece(tr, tc) == null) return true;
        if (dc == 0 && dr == 2 * dir && fr == start &&
                b.getPiece(fr + dir, fc) == null && b.getPiece(tr, tc) == null) return true;
        if (Math.abs(dc) == 1 && dr == dir) {
            IMovable t = b.getPiece(tr, tc);
            return t != null && t.getColor() != getColor();
        }
        return false;
    }
}
