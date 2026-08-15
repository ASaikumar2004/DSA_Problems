package Arrays;

public class CountOccurances {

	public static void main(String[] args) {
		int arr[]={5, 10, 20, 10, 30};
		int index=-1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==10) {
				index=i;
				continue;
			}
		}
		System.out.println(index);
	}
}
