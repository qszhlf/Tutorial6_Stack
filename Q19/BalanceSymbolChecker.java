import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {
    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            // Push opening symbols.
            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (ch == ')' && top != '(') return false;
                if (ch == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String expression = input.nextLine().trim();
        if (!expression.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
        } else if (isBalanced(expression)) {
            System.out.println("Balance");
        } else {
            System.out.println("Unbalance");
        }
        input.close();
    }
}
