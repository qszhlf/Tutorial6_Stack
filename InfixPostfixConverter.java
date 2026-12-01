import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {
    public static int precedence(char operator) {
        switch (operator) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            default: return 0;
        }
    }

    public static String convert(String expression) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();
        // Separate operators and brackets, even without spaces.
        expression = expression.replace('–', '-').replace('−', '-');
        String[] tokens = expression.replaceAll("([+*/()\\-])", " $1 ")
                                    .trim().split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;
            char ch = token.charAt(0);
            if (Character.isDigit(ch)) {
                postfix.append(token).append(" ");
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop()).append(" ");
                }
                if (stack.isEmpty()) throw new IllegalArgumentException("Unbalanced brackets");
                stack.pop();
            } else if ("+-*/".indexOf(ch) >= 0) {
                while (!stack.isEmpty() && stack.peek() != '('
                        && precedence(stack.peek()) >= precedence(ch)) {
                    postfix.append(stack.pop()).append(" ");
                }
                stack.push(ch);
            }
        }
        while (!stack.isEmpty()) {
            char operator = stack.pop();
            if (operator == '(') throw new IllegalArgumentException("Unbalanced brackets");
            postfix.append(operator).append(" ");
        }
        return postfix.toString().trim();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(convert(input.nextLine()));
        input.close();
    }
}
