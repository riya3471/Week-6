package week6workshop;

import java.util.Arrays;
import java.util.Collections;

public class SortingIntegers {

    public static void main(String[] args) {

        Integer[] arr = {5, 2, 10, 4, 8, 8};

        Arrays.sort(arr);
        System.out.println("Ascending Order: " + Arrays.toString(arr));

        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println("Descending Order: " + Arrays.toString(arr));
    }
}