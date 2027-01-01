package ArrayPrograms;

public class ReverseArraySolution2Important {
	public static void main(String[] args) {

		int input[] = { 10, 20, 30, 40 };

		int reverseInput[] = new int[input.length];

		// for printing individual Index
		for (int number : reverseInput) {
			System.out.println(number);
		}

		int reverseIndex = 0;

		for (int index = input.length - 1; index >= 0; index--) {
			reverseInput[reverseIndex] = input[index];
			reverseIndex++;

		}

		for (int number : reverseInput) {
			System.out.print(number + " ");
		}
		System.out.println("---------------------");
		input = reverseInput;
		for (int number : reverseInput) {
			System.out.print(number + " ");
		}

	}

}
