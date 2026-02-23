package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeSort {
	public static void main(String[] args) {
		int arr[] = {3,1,2,4,1,5,2,6,4};
		int n = arr.length;
		System.out.println(Arrays.toString(arr));
		mergeSort(arr,0,n-1);
		System.out.println(Arrays.toString(arr));
	}

	private static void mergeSort(int[] arr, int low, int high) {
//		 TODO Auto-generated method stub
		if(low>=high) return;
		int mid = low + ((high - low) / 2);
		mergeSort(arr,low,mid);
		mergeSort(arr,mid+1,high);
		merge(arr,low,mid,high);
		
	}

	private static void merge(int[] arr, int low, int mid, int high) {
		// TODO Auto-generated method stub
		int left = low;
		int right = mid + 1;
		List<Integer> temp = new ArrayList<>();
		while(left<=mid && right<=high) {
			if(arr[left] < arr[right])
				temp.add(arr[left++]);
			else
				temp.add(arr[right++]);
		}
		
		while(left <= mid)
			temp.add(arr[left++]);;
		while(right<=high)
			temp.add(arr[right++]);
		
		for(int i = low ; i<=high ; i++)
			arr[i] = temp.get(i - low);
	}
}
