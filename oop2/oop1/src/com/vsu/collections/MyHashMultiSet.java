package com.vsu.collections;

import java.util.LinkedList;
import java.util.Objects;

public class MyHashMultiSet<T> implements MySet<T> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private LinkedList<Entry<T>>[] buckets;
    private int size;
    private int capacity;
    private int uniqueCount;

    private static class Entry<T> {
        T element;
        int count;

        Entry(T element, int count) {
            this.element = element;
            this.count = count;
        }
    }

    @SuppressWarnings("unchecked")
    public MyHashMultiSet() {
        this.capacity = DEFAULT_CAPACITY;
        this.buckets = new LinkedList[capacity];
        this.size = 0;
        this.uniqueCount = 0;
    }

    private int hash(T element) {
        int h = element == null ? 0 : element.hashCode();
        return Math.abs(h) % capacity;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        LinkedList<Entry<T>>[] newBuckets = new LinkedList[newCapacity];

        for (LinkedList<Entry<T>> bucket : buckets) {
            if (bucket != null) {
                for (Entry<T> entry : bucket) {
                    int index = Math.abs(entry.element == null ? 0 : entry.element.hashCode()) % newCapacity;
                    if (newBuckets[index] == null) {
                        newBuckets[index] = new LinkedList<>();
                    }
                    newBuckets[index].add(entry);
                }
            }
        }
        buckets = newBuckets;
        capacity = newCapacity;
    }

    @Override
    public boolean add(T element) {
        if ((float)(uniqueCount + 1) / capacity > LOAD_FACTOR) {
            resize();
        }

        int index = hash(element);
        if (buckets[index] == null) {
            buckets[index] = new LinkedList<>();
        }

        for (Entry<T> entry : buckets[index]) {
            if (Objects.equals(entry.element, element)) {
                entry.count++;
                size++;
                return false;
            }
        }

        buckets[index].add(new Entry<>(element, 1));
        size++;
        uniqueCount++;
        return true;
    }

    public void add(T element, int n) {
        for (int i = 0; i < n; i++) {
            add(element);
        }
    }

    @Override
    public boolean remove(T element) {
        int index = hash(element);
        if (buckets[index] != null) {
            for (int i = 0; i < buckets[index].size(); i++) {
                Entry<T> entry = buckets[index].get(i);
                if (Objects.equals(entry.element, element)) {
                    entry.count--;
                    size--;
                    if (entry.count <= 0) {
                        buckets[index].remove(i);
                        uniqueCount--;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public boolean removeAll(T element) {
        int index = hash(element);
        if (buckets[index] != null) {
            for (int i = 0; i < buckets[index].size(); i++) {
                Entry<T> entry = buckets[index].get(i);
                if (Objects.equals(entry.element, element)) {
                    size -= entry.count;
                    buckets[index].remove(i);
                    uniqueCount--;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean contains(T element) {
        return count(element) > 0;
    }

    public int count(T element) {
        int index = hash(element);
        if (buckets[index] != null) {
            for (Entry<T> entry : buckets[index]) {
                if (Objects.equals(entry.element, element)) {
                    return entry.count;
                }
            }
        }
        return 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int uniqueSize() {
        return uniqueCount;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        for (int i = 0; i < capacity; i++) {
            buckets[i] = null;
        }
        size = 0;
        uniqueCount = 0;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        int idx = 0;
        for (LinkedList<Entry<T>> bucket : buckets) {
            if (bucket != null) {
                for (Entry<T> entry : bucket) {
                    for (int i = 0; i < entry.count; i++) {
                        result[idx++] = entry.element;
                    }
                }
            }
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (LinkedList<Entry<T>> bucket : buckets) {
            if (bucket != null) {
                for (Entry<T> entry : bucket) {
                    if (!first) sb.append(", ");
                    sb.append(entry.element).append(" x").append(entry.count);
                    first = false;
                }
            }
        }
        sb.append("}");
        return sb.toString();
    }
}