package dsa;

public class MaxOfThree {
	public static void main(String[] args) {
		System.out.println(findMax(-10,-20,-30));
	}

	private static Integer findMax(int... nums ) {
		// TODO Auto-generated method stub
		int largest = Integer.MIN_VALUE;
		for(int ele : nums)
			largest = Math.max(largest, ele);
		return largest;
	}
}
