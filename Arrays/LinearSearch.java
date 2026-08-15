package Arrays;

public class LinearSearch {

	public static void main(String[] args) {
		int arr[]= {10, 20, 30, 40, 50};
		int index=-1;
		int key=100;
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]==key) {
				index=i;
				break;
			}
		}
		
		System.out.println(index);
	}
}
