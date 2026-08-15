package Arrays;

public class DiffMinMax {
	
	public static void main(String[] args) {
		int []arr={10, 5, 25, 8, 15};
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		for(int num:arr) {
			if(num>max) {
				max=num;
			}
		}
		
		for(int num:arr) {
			if(num<min) {
				min=num;
			}
		}
		
		int diff=max-min;
		System.out.println(diff);
	}

}
