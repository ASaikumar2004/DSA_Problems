package Arrays;

public class SecondLargest {
	
	public static void main(String[] args) {
		
		int []arr= {10, 25, 5, 40, 30};

		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		
		for(int num:arr) {
			if(num>max) {
				smax=max;
				max=num;
			}
			else if(num > smax && num!=max) {
				smax=num;
			}
		}
		System.out.println("Largest = "+max);
		System.out.println("Second largest = "+smax);
		
		
	}
	
}
