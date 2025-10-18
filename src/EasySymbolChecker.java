import java.io.*;
import java.util.Stack;

public class EasySymbolChecker {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java EasySymbolChecker <filename>");
            return;
        }

        String filename = args[0];
        Stack<Character> stack = new Stack<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            int ch;
            while ((ch = reader.read()) != -1) {
                char c = (char) ch;

                if (c == '(' || c == '{' || c == '[') {
                    stack.push(c);
                } else if (c == ')' || c == '}' || c == ']') {
                    if (stack.isEmpty()) {
                        System.out.println("Unmatched closing: " + c);
                        return;
                    }
                    char open = stack.pop();
                    if (!matches(open, c)) {
                        System.out.println("Mismatched: " + open + " and " + c);
                        return;
                    }
                }
            }

            if (stack.isEmpty()) {
                System.out.println("All symbols matched correctly!");
            } else {
                System.out.println("Unmatched opening symbol(s): " + stack);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }
}
