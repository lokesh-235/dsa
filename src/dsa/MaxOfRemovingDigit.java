package dsa;

import java.util.ArrayList;
import java.util.List;

public class MaxOfRemovingDigit {
	public static void main(String[] args) {
		String str = "1321";
		char c = '1';
		int res = findMaxOfRemovingDigit(str,c);
		System.out.println(res);
		
	}

	private static int findMaxOfRemovingDigit(String str, char c) {
		// TODO Auto-generated method stub
		int n = str.length();
		List<Integer> list = new ArrayList<>();
		for(int i=0;i<n;i++) {
//			if(str.charAt(i)==c) {
//				int num = Integer.parseInt(str.substring(0,i) + str.substring(i+1,n));
//				list.add(num);
//			}
			
			if(str.charAt(i)==c) {
				StringBuilder strb = new StringBuilder(str);
				strb.deleteCharAt(i);
				list.add(Integer.parseInt(strb.toString()));
			}
		}
		System.out.println(list);
		return list.stream().max(Integer::compareTo).orElseThrow(()->new RuntimeException("This is not an integer"));
	}
	
	
}
