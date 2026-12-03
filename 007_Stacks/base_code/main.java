import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input: ");
		String input = sc.nextLine();

		System.out.println("Output: " + ConvertInfixToPostfix(input));

	}

	public static int GetPriority(char c) {
		if(c == '(' || c == ')') return 0;
		else if(c == '+' || c == '-') return 1;
		else if(c == '*' || c == '/') return 2;
		else return 3;

	}

	public static String ConvertInfixToPostfix(String input) {
		String output = "";
		myStack stack = new myStack();

		for(int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);

			if(Character.isWhitespace(c)) {
				continue;
			}
			else if(c >= '0' && c <= '9') {
				output += c;
			}
			else if(c == '(') {
				stack.push(c);
			}
			else if(c == ')') {
				while(!stack.isEmpty() && stack.peek() != '(') {
					output += (char)stack.pop();
				}
				stack.pop();
			}
			else {
				while(!stack.isEmpty() && stack.peek() != '('
						&& GetPriority((char)stack.peek()) >= GetPriority(c)) {
					output += (char)stack.pop();
				}
				stack.push(c);
			}
		}

		while(!stack.isEmpty()) {
			output += (char)stack.pop();
		}

		return output;
	}
}
