package week6workshop;

import java.util.ArrayList;

public class Arraylist {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Ram");
        students.add("Sita");
        students.add("Hari");
        students.add("Gita");

        System.out.println("Student List: " + students);

        students.remove("Hari");

        System.out.println("After Removal: " + students);

        ArrayList<String> examinees = new ArrayList<>();

        examinees.add("A");
        examinees.add("B");
        examinees.add("C");
        examinees.add("D");
        examinees.add("E");

        System.out.println("Examinee List: " + examinees);

        examinees.remove("C");

        System.out.println("After Withdrawal: " + examinees);
    }
}