package com.vsu.chess.model;

import java.util.HashMap;
import java.util.Map;

public class PieceFactory {
    @FunctionalInterface
    public interface Creator { IMovable create(Color c); }

    private static final Map<Character, Creator> REGISTRY = new HashMap<>();

    static {
        REGISTRY.put('K', King::new);
        REGISTRY.put('Q', Queen::new);
        REGISTRY.put('R', Rook::new);
        REGISTRY.put('B', Bishop::new);
        REGISTRY.put('N', Knight::new);
        REGISTRY.put('P', Pawn::new);
    }

    public static void register(char symbol, Creator creator) {
        REGISTRY.put(Character.toUpperCase(symbol), creator);
    }

    public static IMovable create(char symbol, Color color) {
        Creator c = REGISTRY.get(Character.toUpperCase(symbol));
        if (c == null) throw new IllegalArgumentException("UnknownR piece: " + symbol);
        return c.create(color);
    }
}