package Arrays;

import java.util.HashMap;
import java.util.Map;

public class CountRepeated {
	
	public static void countrep(int arr[]) {
		Map<Integer, Integer> m=new HashMap<>();
		
		for(int num:arr) {
			m.put(num,m.getOrDefault(num, 0)+1);
		}
		
		int count=0;
		for(int num:m.values()) {
			
			if(num>1) {
				count++;
			}	
		}
		System.out.println(count);
	}
	public static void main(String[] args) {
		int arr[]={10, 20, 10, 30, 20, 40, 50, 50};
		countrep(arr);
	}

}
