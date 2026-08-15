package Arrays;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicates {
	
	public static void fd(int[] arr) {
		Set<Integer> seen=new HashSet<>();
		Set<Integer> Duplicates=new HashSet<>();
		
		for(int num:arr) {
			if(!seen.add(num)) {
				Duplicates.add(num);
			}
		}
		
		System.out.println(Duplicates);
		
	}
	
	public static void main(String[] args) {
		int arr[] = {10, 20, 30, 20, 40, 10};
		fd(arr);
	}

}
