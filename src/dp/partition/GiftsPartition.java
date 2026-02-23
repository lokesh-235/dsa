package dp.partition;

import java.util.HashSet;
import java.util.Set;

public class GiftsPartition {
	public static void main(String[] args) {
		int arr[] = {1,1,2,2,3,3};
		int k = 3;
		
		int ans = sol(arr,0,k);
		System.out.println(ans);
	}

	private static int sol(int[] arr, int ind, int k) {
		// TODO Auto-generated method stub
		if(k==0) return ind==arr.length ? 0 : Integer.MIN_VALUE;
		
		if(ind==arr.length) return Integer.MIN_VALUE;
		
		Set<Integer> set = new HashSet<>();
		
		int maxi = 0;
		
		for(int j=ind;j<arr.length;j++) {
			set.add(arr[j]);
			int val = set.size() + sol(arr,j+1,k-1);
			maxi = Math.max(maxi, val);
			
		}
		return maxi;
	}
}
