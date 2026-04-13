package week6workshop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class BinarySearchArrayList {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9, 11, 13));

        int target = 7;

        int index = Collections.binarySearch(list, target);

        if (index >= 0) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}