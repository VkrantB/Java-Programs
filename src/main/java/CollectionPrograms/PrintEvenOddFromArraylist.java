package CollectionPrograms;

import java.util.ArrayList;

public class PrintEvenOddFromArraylist {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(24);
		al.add(null);
		al.add("Java");
		al.add(12.8);
		al.add(17);
		al.add(null);

		for (Object o : al) {
			if (o instanceof Integer) {
				Integer i = (Integer) o;
				int x = i.intValue();

				if (x % 2 == 0) {
					System.out.println("The number is EVEN :" + x);
				} else {
					System.out.println("The number is ODD :"+ x);
				}
			}
		}

	}

}
