package practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

public class WeightOfParenthesis {
	static Map<Integer,Integer> map = new HashMap<>();
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			String str = sc.next();
			getClosingIndex(str);
		}
		System.out.println(map);
	}

	private static void getClosingIndex(String str) {
		// TODO Auto-generated method stub
		int n = str.length();
	    Stack<Integer> stack = new Stack<>();
	    
	    for(int i = 0;i<n;i++) {
	    	char c = str.charAt(i);
	    	if(c==')') {
	    		int startIndex = stack.pop();
	    		map.put(startIndex, i);
	    	}
	    	
	    	else
	    		stack.push(i);
	    }
	}
}
