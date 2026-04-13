package week6workshop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class SortingColors {

    public static void main(String[] args) {

        ArrayList<String> colors = new ArrayList<>(Arrays.asList(
                "Red", "Blue", "Violet", "Yellow", "Black"
        ));

        Collections.sort(colors);
        System.out.println("Ascending Order: " + colors);

        Collections.sort(colors, Collections.reverseOrder());
        System.out.println("Descending Order: " + colors);
    }
}