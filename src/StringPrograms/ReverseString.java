package StringPrograms;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		String revName = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			revName = revName + name.charAt(i);
		}
		System.out.println(revName);
		
		//Using Built in method
		StringBuilder string= new StringBuilder(sc.next());
		System.out.println(string.reverse());
		

	}

}
