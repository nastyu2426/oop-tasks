package com.vsu.chess.model;

public class Rook extends AbstractPiece {
    public Rook(Color c) { super(c); }
    @Override public char getUnicodeSymbol() { return getColor() == Color.WHITE ? '\u2656' : '\u265C'; }
    @Override
    public boolean canMove(int fr, int fc, int tr, int tc, IBoard b) {
        return (fr == tr || fc == tc) && b.isClearPath(fr, fc, tr, tc);
    }
}