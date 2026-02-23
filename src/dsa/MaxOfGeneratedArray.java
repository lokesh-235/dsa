package dsa;

import java.util.Arrays;

public class MaxOfGeneratedArray {
	public static void main(String[] args) {
		int n = 90;
	    int arr[] = new int[n+2];
	    arr[0] = 0;
	    arr[1] = 1;
	    for(int i = 1;i<(n/2)+1;i++) {
	    	arr[2 * i] = arr[i];
	    	arr[(2 * i) + 1] = arr[i] + arr[i+1];
	    }
	    System.out.println(Arrays.toString(arr));
	    
	    System.out.println(Arrays.stream(arr).max().orElseThrow( () ->new IllegalArgumentException("not an int")));
	}
}
