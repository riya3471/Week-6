package week6workshop;

import java.util.LinkedList;

public class Linkedlist {

    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.addFirst(50);
        list.addFirst(9);
        list.addLast(20);
        list.addLast(30);

        System.out.println("LinkedList: " + list);

        if (list.isEmpty()) {
            System.out.println("LinkedList is empty");
        } else {
            System.out.println("LinkedList is not empty");
        }
    }
}