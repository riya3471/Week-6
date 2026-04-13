package week6workshop;

import java.util.ArrayDeque;

public class PrinterQueue {

    public static void main(String[] args) {

        ArrayDeque<String> queue = new ArrayDeque<>();

        queue.add("Document1");
        queue.add("Document2");
        queue.add("Document3");

        queue.remove();

        queue.add("Document4");
        queue.add("Document5");

        System.out.println("Next Print Job: " + queue.peek());
        System.out.println("Print Queue: " + queue);
    }
}