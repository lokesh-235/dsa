package dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class MaxOfXor {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int exp = sc.nextInt();
		int pow[] = new int[] {133,78} ;
		int bonus[] = new int[] {0,10};
		
//		for(int i=0;i<n;i++)
//			pow[i] = sc.nextInt();
//		
//		for(int i=0;i<n;i++)
//			bonus[i] = sc.nextInt();
		
		List<int[]> list = new ArrayList<>();
		
		for(int i=0;i<n;i++)
			list.add(new int[] {pow[i],bonus[i]});
		
		Collections.sort(list,Comparator.comparingInt(arr -> arr[0]));
		
		list.stream().forEach(arr -> System.out.print(Arrays.toString(arr)+" "));
		int count = 0;
		for(int i=0;i<n;i++) {
			int p = list.get(i)[0];
			int b = list.get(i)[1];
			if(exp >= p) {
				exp += b;
				count++;
			}
			else
				break;
		}
		System.out.println();
		System.out.println(count);
		
	}
}
