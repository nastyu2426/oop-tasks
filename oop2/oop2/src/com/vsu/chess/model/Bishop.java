package com.vsu.chess.model;

public class Bishop extends AbstractPiece {
    public Bishop(Color c) { super(c); }
    @Override public char getUnicodeSymbol() { return getColor() == Color.WHITE ? '\u2657' : '\u265D'; }
    @Override
    public boolean canMove(int fr, int fc, int tr, int tc, IBoard b) {
        return Math.abs(tr - fr) == Math.abs(tc - fc) && b.isClearPath(fr, fc, tr, tc);
    }
}
