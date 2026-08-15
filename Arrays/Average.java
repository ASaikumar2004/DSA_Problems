package Arrays;

public class Average {
	
	public static void main(String[] args) {
		int []arr={10, 20, 30, 40, 50};
		int sum=0;
		int n=arr.length;
		for(int num:arr) {
			sum+=num;
		}
		
		int avg=sum/n;
		System.out.println(avg);
	}

}
