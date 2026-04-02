import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Input string: ");
        String str = in.next();

        Stack<Character> st = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(' || str.charAt(i) == '[') {
                st.push(str.charAt(i));
            } else {
                if (str.charAt(i) == ')' || str.charAt(i) == ']') {
                    if (st.isEmpty()) {
                        i++;
                        System.out.println("Wrong symbol at " + i);
                        System.exit(0);
                    }
                    char top = st.peek();
                    if ((str.charAt(i) == ')' && top != '(') ||
                            (str.charAt(i) == ']' && top != '[')) {
                        i++;
                        System.out.println("Wrong symbol at " + i);
                        System.exit(0);
                    }
                    st.pop();
                }
            }
        }
            if (st.isEmpty()) {
                System.out.println("Brackets in string are balanced");
            } else {
                System.out.println("There are some not closed brackets at the end of string");
            }
    }
}
