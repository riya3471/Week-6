package week6workshop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayListRotate {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        int A = 2;

        Collections.rotate(list, A);

        System.out.println("Rotated ArrayList: " + list);
    }
}