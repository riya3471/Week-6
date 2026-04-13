package week6workshop;

import java.util.TreeSet;

public class TreeSetNames {

    public static void main(String[] args) {

        TreeSet<String> names = new TreeSet<>();

        names.add("Ram");
        names.add("Hari");
        names.add("Sita");
        names.add("Gita");
        names.add("Reeya");

        System.out.println("Names in Alphabetical Order: " + names);
    }
}