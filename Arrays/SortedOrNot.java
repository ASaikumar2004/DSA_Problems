package Arrays;

public class SortedOrNot {
	
	public static void main(String[] args) {
		int arr[]= {50, 40, 30, 20, 10};
		boolean sorted=true;
		for(int i=1;i<arr.length;i++) {
			if(arr[i] > arr[i-1]) {
				sorted = false;
				break;
			}
		}
		
		if(sorted) {
			System.out.println("Sorted");
		}
		else {
			System.out.println("not Sorted");
		}
		
	}

}
