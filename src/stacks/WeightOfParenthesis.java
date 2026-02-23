package stacks;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

public class WeightOfParenthesis {
	
	public static Map<Integer,Integer> map = new HashMap<>();
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		int n = str.length();
		getClosingParenthesis(str);
		int res = calcWeightOfParenthesis(str,0,n-1);
		System.out.println(res);
	}

	private static int calcWeightOfParenthesis(String str, int low, int high) {
		// TODO Auto-generated method stub
		if(low+1==high)
			return 1;
		else {
			int mid = map.get(low);
			if(mid==high)
				return 2 * calcWeightOfParenthesis(str, low + 1, high - 1);
			else
				return calcWeightOfParenthesis(str, low, mid) 
						+ calcWeightOfParenthesis(str, mid + 1, high);
		}
	}

	private static void getClosingParenthesis(String str) {
		// TODO Auto-generated method stub
		Stack<Integer> stack = new Stack<>();
		
		for(int i = 0;i<str.length();i++) {
			if(str.charAt(i)==')') {
				Integer startIndex = stack.pop();
				map.put(startIndex, i);
			}
			else
				stack.push(i);
		}
		
		System.out.println(map);
	}
	
	
}
