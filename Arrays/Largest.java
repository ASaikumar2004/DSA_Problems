package Arrays;

public class Largest {

	public static void main(String[] args) {
		int arr[]={12, 45, 7, 89, 34};
		int max=Integer.MIN_VALUE;
		for(int num:arr) {
			if(num > max) {
				max=num;
			}
		}
		
		System.out.println("largest is: "+max);
	}
}
