package week6workshop;

import java.util.HashMap;
import java.util.Map;

public class CountryCapitals {

    static void printMap(HashMap<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    static String getCapital(HashMap<String, String> map, String country) {
        return map.get(country);
    }

    static boolean containsCapital(HashMap<String, String> map, String capital) {
        return map.containsValue(capital);
    }

    public static void main(String[] args) {

        HashMap<String, String> countryCapitals = new HashMap<>();

        countryCapitals.put("Nepal", "Kathmandu");
        countryCapitals.put("India", "New Delhi");
        countryCapitals.put("Japan", "Tokyo");
        countryCapitals.put("USA", "Washington");
        countryCapitals.put("Bangladesh", "Dhaka");

        printMap(countryCapitals);

        System.out.println("Capital of Nepal: " + getCapital(countryCapitals, "Nepal"));

        System.out.println("Contains Tokyo? " + containsCapital(countryCapitals, "Tokyo"));

        System.out.println("Iterating Map:");
        for (Map.Entry<String, String> entry : countryCapitals.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}