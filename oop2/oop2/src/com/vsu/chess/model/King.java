package com.vsu.chess.model;

public class King extends AbstractPiece {
    public King(Color c) { super(c); }
    @Override public char getUnicodeSymbol() { return getColor() == Color.WHITE ? '\u2654' : '\u265A'; }
    @Override
    public boolean canMove(int fr, int fc, int tr, int tc, IBoard b) {
        int dr = Math.abs(tr - fr), dc = Math.abs(tc - fc);
        return dr <= 1 && dc <= 1 && (dr + dc > 0);
    }
}