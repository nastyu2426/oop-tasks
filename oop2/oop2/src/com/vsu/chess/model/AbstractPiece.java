package com.vsu.chess.model;

public abstract class AbstractPiece implements IMovable {
    private final Color color;
    private boolean moved;

    protected AbstractPiece(Color color) {
        this.color = color;
        this.moved = false;
    }

    @Override public Color getColor() { return color; }
    @Override public boolean hasMoved() { return moved; }
    @Override public void markMoved() { moved = true; }
}