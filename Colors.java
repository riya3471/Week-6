package week6workshop;

import java.util.Collections;
import java.util.LinkedList;

public class Colors {

    public static void main(String[] args) {

        LinkedList<String> colors = new LinkedList<>();

        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Black");

        for (String color : colors) {
            System.out.println(color);
        }

        System.out.println("Contains Red: " + colors.contains("Red"));

        Collections.shuffle(colors);
        System.out.println("Shuffled: " + colors);

        Collections.sort(colors);
        System.out.println("Ascending Order: " + colors);
    }
}