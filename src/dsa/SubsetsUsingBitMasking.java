package dsa;

import java.util.ArrayList;

public class SubsetsUsingBitMasking {
	public static void main(String[] args) {   
		int nums[] = {1,2,3,4};
		int n = nums.length;
		int total = 1<<n;
		ArrayList<ArrayList<Integer>> res = new ArrayList<>();
		for(int i=0;i<total;i++) {
			ArrayList<Integer> temp = new ArrayList<>();
			for(int j=0;j<n;j++) {
				if((i & (1<<j)) !=0 ) {
					temp.add(nums[j]);
				}
			}
			res.add(temp);
		}
		System.out.println(res);
	}
}
