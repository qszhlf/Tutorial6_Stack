import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        String expression = input.nextLine().trim();

        // Check for the end-of-expression symbol.
        if (!expression.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            input.close();
            return;
        }

        String[] tokens = expression.replace(";", " ; ").trim().split("\\s+");
        for (String token : tokens) {
            if (token.equals(";")) break;
            if (token.matches("\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                // The first popped value is the right operand.
                if (stack.size() < 2) {
                    System.out.println("ERROR: invalid postfix expression");
                    input.close();
                    return;
                }
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result;
                switch (token) {
                    case "+": result = operand1 + operand2; break;
                    case "-": result = operand1 - operand2; break;
                    case "*": result = operand1 * operand2; break;
                    case "/":
                        if (operand2 == 0) {
                            System.out.println("ERROR: division by zero");
                            input.close();
                            return;
                        }
                        result = operand1 / operand2;
                        break;
                    default:
                        System.out.println("ERROR: invalid postfix expression");
                        input.close();
                        return;
                }
                stack.push(result);
            }
        }
        if (stack.size() == 1) {
            System.out.println(stack.pop());
        } else {
            System.out.println("ERROR: invalid postfix expression");
        }
        input.close();
    }
}
