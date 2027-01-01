package ArrayPrograms;

public class SecondLargestNumberInArray {
	public static void main(String[] args) {
		int num[] = {10,20,54,37,86,42,-74};
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		System.out.println(largest);
		
		
		for (int i=0; i <num.length; i++ ) {
			
			if(num[i] > largest) {
				secondLargest=largest;
				largest = num[i];
			} else if (num[i] > secondLargest && num[i] != largest) {
				secondLargest = num[i];
			}
		}
		System.out.println("Largest Number is: " + largest);
		System.out.println("Second Largest Number is: " + secondLargest);
	
	}
}
