package dsa;

public class MinPathOfTriangleArray {
	public static void main(String[] args) {
		int arr[][] = {{2},{3,4},{6,5,7},{4,1,3,8}};
		
		int res = sol(arr,0,0);
		
		System.out.println(res);
	}

	private static int sol(int[][] arr, int row,int col) {
		
		if(row==arr.length)
			return 0;
		
		int left = sol(arr,row+1,col);
		int right = sol(arr,row+1,col+1);
		
		
		
		return arr[row][col]+Math.min(left, right);
	}
}
