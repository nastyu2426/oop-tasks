package com.vsu.collections;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== HashSet =====");
        MyHashSet<String> set = new MyHashSet<>();

        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");
        set.add("Go");

        System.out.println("Множество: " + set);
        System.out.println("Размер: " + set.size());
        System.out.println("Содержит 'Java': " + set.contains("Java"));
        System.out.println("Содержит 'Ruby': " + set.contains("Ruby"));

        set.remove("Python");
        System.out.println("После удаления 'Python': " + set);
        System.out.println("Размер: " + set.size());

        set.clear();
        System.out.println("После clear(): " + set + ", размер: " + set.size());

        System.out.println("\n===== HashMultiSet =====");
        MyHashMultiSet<String> multiSet = new MyHashMultiSet<>();

        multiSet.add("яблоко");
        multiSet.add("яблоко");
        multiSet.add("яблоко");
        multiSet.add("банан");
        multiSet.add("банан");
        multiSet.add("апельсин");

        System.out.println("Мультимножество: " + multiSet);
        System.out.println("Общий размер: " + multiSet.size());
        System.out.println("Уникальных: " + multiSet.uniqueSize());
        System.out.println("Количество 'яблоко': " + multiSet.count("яблоко"));
        System.out.println("Количество 'банан': " + multiSet.count("банан"));
        System.out.println("Количество 'груша': " + multiSet.count("груша"));

        multiSet.remove("яблоко");
        System.out.println("После удаления одного 'яблоко': " + multiSet);
        System.out.println("Количество 'яблоко': " + multiSet.count("яблоко"));

        multiSet.removeAll("банан");
        System.out.println("После removeAll('банан'): " + multiSet);

        MyHashMultiSet<Integer> numSet = new MyHashMultiSet<>();
        numSet.add(5, 4);
        numSet.add(10, 2);
        System.out.println("\nЧисловое мультимножество: " + numSet);
        System.out.println("Размер: " + numSet.size());
    }
}
