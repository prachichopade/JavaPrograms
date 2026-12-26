package StringPrograms;

import java.util.Scanner;

public class VowelsAndConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		int vowels = 0;
		int consonants = 0;
		for (int i = 0; i < str.length(); i++) {

			if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
					|| str.charAt(i) == 'u' || str.charAt(i) == 'A' || str.charAt(i) == 'E' || str.charAt(i) == 'O'
					|| str.charAt(i) == 'U' || str.charAt(i) == 'I') {
				vowels = vowels + 1;
			} else {
				consonants += 1;
			}
		}

		System.out.println("Vowels are " + vowels + "Consonants are " + consonants);

	}

}
