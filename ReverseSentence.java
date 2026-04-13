package week6workshop;

import java.util.Stack;

public class ReverseSentence {

    public static void main(String[] args) {

        String sentence = "Hello World";

        Stack<String> stack = new Stack<>();

        String[] words = sentence.split(" ");

        for (String word : words) {
            stack.push(word);
        }

        String reversed = "";

        while (!stack.isEmpty()) {
            reversed += stack.pop() + " ";
        }

        System.out.println(reversed.trim());
    }
}