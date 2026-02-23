package sorting;

import java.util.Arrays;

public class QuickSort {
	public static void main(String[] args) {
		int arr[] = {3,1,2,4,1,5,2,6,4};
		int n = arr.length;
		System.out.println(Arrays.toString(arr));
		quickSort(arr,0,n-1);
		System.out.println(Arrays.toString(arr));
	}

	private static void quickSort(int[] arr, int i, int j) {
		// TODO Auto-generated method stub
		
	}
}
