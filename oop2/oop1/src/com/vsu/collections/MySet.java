package com.vsu.collections;

public interface MySet<T> {
    boolean add(T element);
    boolean remove(T element);
    boolean contains(T element);
    int size();
    boolean isEmpty();
    void clear();
    Object[] toArray();
}