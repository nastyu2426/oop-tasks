package com.vsu.collections;

import java.util.LinkedList;

public class MyHashSet<T> implements MySet<T> {

    private static final int CAP = 16;
    private LinkedList<T>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashSet() {
        buckets = new LinkedList[CAP];
        size = 0;
    }

    private int hash(T e) {
        int h = (e == null) ? 0 : e.hashCode();
        return Math.abs(h) % CAP;
    }

    public boolean add(T e) {
        if (contains(e)) return false;
        int i = hash(e);
        if (buckets[i] == null) buckets[i] = new LinkedList<>();
        buckets[i].add(e);
        size++;
        return true;
    }

    @Override
    public boolean remove(T e) {
        int i = hash(e);
        if (buckets[i] != null && buckets[i].remove(e)) { size--; return true; }
        return false;
    }

    @Override
    public boolean contains(T e) {
        int i = hash(e);
        return buckets[i] != null && buckets[i].contains(e);
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public void clear() {
        for (int i = 0; i < CAP; i++) buckets[i] = null;
        size = 0;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        int idx = 0;
        for (LinkedList<T> b : buckets) {
            if (b != null) for (T e : b) result[idx++] = e;
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
            boolean first = true;
        for (LinkedList<T> b : buckets) {
                if (b != null) for (T e : b) {
                    if (!first) sb.append(", ");
                    sb.append(e);
                    first = false;
                }
            }
        return sb.append("}").toString();
    }
}