package com.vsu.chess.model;

public interface IMovable {
    char getUnicodeSymbol();
    Color getColor();
    boolean hasMoved();
    void markMoved();
    boolean canMove(int fromRow, int fromCol, int toRow, int toCol, IBoard board);
}
