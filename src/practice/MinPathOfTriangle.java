package practice;

public class MinPathOfTriangle {
	public static void main(String[] args) {
		int arr[][] = {{2},{3,4},{6,5,4},{4,8,3,2}};
		int res = sol(arr,0,0);
		System.out.println(res);
	}

	private static int sol(int[][] arr, int row, int col) {
		// TODO Auto-generated method stub
		if(row == arr.length)
			return 0;
		
		int left = sol(arr,row+1,col);
		int right = sol(arr,row+1,col+1);
		
		return arr[row][col]+Math.min(left, right);
	}
}
