package week6workshop;

import java.util.Stack;

public class StackTasks {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Read");
        stack.push("Write");
        stack.push("Code");

        stack.pop();

        stack.push("Debug");
        stack.push("Test");

        System.out.println("Top Task: " + stack.peek());
        System.out.println("Stack: " + stack);
    }
}