package ArrayPrograms;

public class ReverseArraySolution1 {
	public static void main(String[] args) {
		// Using 2 Pointer Approach
		int input[] = { 10, 20, 30, 40, 50 };

		int left = 0;
		int right = input.length - 1;
		int temp;
		System.out.println("Before Swapping");
		for (int number : input) {
			System.out.print(number + " ");
		}
		System.out.println();
		System.out.println("After Swapping");
		while (right > left) {
			temp = input[left];
			input[left] = input[right];
			input[right] = temp;
			left++;
			right--;
		}
		for (int number : input) {
			System.out.print(number + " ");
		}
	}

}
