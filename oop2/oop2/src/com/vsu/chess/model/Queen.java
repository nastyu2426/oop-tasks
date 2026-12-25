package com.vsu.chess.model;

public class Queen extends AbstractPiece {
    public Queen(Color c) { super(c); }
    @Override public char getUnicodeSymbol() { return getColor() == Color.WHITE ? '\u2655' : '\u265B'; }
    @Override
    public boolean canMove(int fr, int fc, int tr, int tc, IBoard b) {
        boolean straight = (fr == tr || fc == tc);
        boolean diagonal = Math.abs(tr - fr) == Math.abs(tc - fc);
        return (straight || diagonal) && b.isClearPath(fr, fc, tr, tc);
    }
}
