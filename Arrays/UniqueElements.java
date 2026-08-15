package Arrays;

import java.util.HashMap;
import java.util.Map;

public class UniqueElements {

	public static void finduniqueelements(int[] arr) {
		Map<Integer, Integer> frequency = new HashMap<>();

		for (int num : arr) {
			frequency.put(num, frequency.getOrDefault(num, 0) + 1);
		}

		for (int num : arr) {
			if (frequency.get(num) == 1) {
				System.out.println(num);
			}
		}
	}
	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 10, 20, 40 };
		finduniqueelements(arr);
	}

}
