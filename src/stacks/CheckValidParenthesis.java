package stacks;

import java.util.Scanner;
import java.util.Stack;

public class CheckValidParenthesis {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		
		System.out.println(isValidParenthis(str) ? "Valid" : "Not Valid");
	}

	private static boolean isValidParenthis(String str) {
		// TODO Auto-generated method stub
		Stack<Character> stack = new Stack<>();
		for(int i = 0;i<str.length() ; i++) {
			char c = str.charAt(i);
			
			if(c==')' &&  !stack.isEmpty() && stack.getLast()=='(')
				stack.pop();
			else if(c=='(')
				stack.push(c);
			else
				return false;
		}
		return stack.isEmpty();
	}
}
