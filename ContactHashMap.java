package week6workshop;

import java.util.HashMap;

public class ContactHashMap {

    public static void main(String[] args) {

        HashMap<String, String> contacts = new HashMap<>();

        contacts.put("Ram", "9800000001");
        contacts.put("Sita", "9800076002");
        contacts.put("Hari", "9800000003");
        contacts.put("Gita", "9800000004");
        contacts.put("Riya", "9800000005");

        System.out.println("Contact List: " + contacts);
    }
}