package ru;

import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        LinkedList<String> states = new LinkedList<>();

        states.add("Германия");
        states.add("Франция");

        states.addFirst("Испания");
        states.addLast("Италия");

        System.out.println("Первый: " + states.getFirst());
        System.out.println("Последний: " + states.getLast());

        System.out.println("Количество: " + states.size());

        states.removeFirst();
        states.removeLast();

        System.out.println("После удаления:");

        for (String state : states) {
            System.out.println(state);
        }
    }
}
