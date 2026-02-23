package cses;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class DiceCombinations {
	private static int MOD = 1_000_000_007;
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int sum = Integer.parseInt(br.readLine());
		
		int dp[] = new int[sum+1];
		
		Arrays.fill(dp, -1);
		
		System.out.println(f(sum,dp));
		
	}

	private static int f(int sum,int dp[]) {
		// TODO Auto-generated method stub
		if(sum==0) return 1;
		
		if(dp[sum]!=-1) return dp[sum];
		
		int ans = 0;
		
		for(int i=1;i<=6;i++) {
			if(sum-i>=0)
				ans = ans + f(sum-i,dp);
			
			if(ans>=MOD)
				ans-=MOD;
			
		}
		
		return dp[sum]= ans;
	}
	
	
}
