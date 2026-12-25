package com.vsu.chess.model;

public class Knight extends AbstractPiece {
    public Knight(Color c) { super(c); }
    @Override public char getUnicodeSymbol() { return getColor() == Color.WHITE ? '\u2658' : '\u265E'; }
    @Override
    public boolean canMove(int fr, int fc, int tr, int tc, IBoard b) {
        int dr = Math.abs(tr - fr), dc = Math.abs(tc - fc);
        return (dr == 2 && dc == 1) || (dr == 1 && dc == 2);
    }
}
