import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {
    public static boolean isBalanced(String html) {
        Stack<String> stack = new Stack<>();
        // Recognize p, b, i and u, including the sample tag </ p>.
        Pattern pattern = Pattern.compile("<\\s*(/?)\\s*([pbiu])\\s*>",
                                          Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(html);
        while (matcher.find()) {
            String closing = matcher.group(1);
            String tag = matcher.group(2).toLowerCase(java.util.Locale.ROOT);
            if (closing.isEmpty()) {
                stack.push(tag);
            } else {
                if (stack.isEmpty()) return false;
                if (!stack.pop().equals(tag)) return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String html = input.nextLine();
        System.out.println(isBalanced(html) ? "Balance" : "Not balance");
        input.close();
    }
}
