package numberProgramms;

public class FibonnaciSeries {
	public static void main(String[] args) {
		int number=5;
		
		int first=0;
		int second=1;
		int next;
		
		if(number ==1) {
			System.out.println(first);
			System.exit(0);
		}
		System.out.print(first + " " + second+ " ");
		
		for(int i=2; i<number; i++) {
			
			next=first + second;
			System.out.print(next + " ");
			
			first = second;
			second = next;
		}
	}
}
