package Arrays;

public class CountFrequency {
	
	public static int countfeq(int []arr, int target) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				count++;
			}
		}
		return count;
	}
	
	
	public static void main(String[] args) {
		int arr[]= {10,20,30,10,40,10};
		System.out.println(countfeq(arr,10));
	}

}
