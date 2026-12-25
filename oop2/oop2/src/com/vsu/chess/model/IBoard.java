package com.vsu.chess.model;

public interface IBoard {
    IMovable getPiece(int row, int col);
    void setPiece(int row, int col, IMovable piece);
    IMovable removePiece(int row, int col);
    boolean isClearPath(int fr, int fc, int tr, int tc);
    int[] findKing(Color color);
}
