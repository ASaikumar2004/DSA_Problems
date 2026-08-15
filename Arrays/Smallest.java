package Arrays;

public class Smallest {
	public static void main(String[] args) {
		int arr[]={12, -5, 7, 89, -34};
		int min=Integer.MAX_VALUE;
		for(int num:arr) {
			if(num<min) {
				min=num;
			}
		}
		
		System.out.println(min);
	}

}
