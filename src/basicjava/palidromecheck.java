package basicjava;

import java.util.Scanner;

public class palidromecheck {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string: ");

		String word = sc.nextLine();
		String reversed = "";
		for (int i = word.length() - 1; i>=0; i--)
		{
			reversed += word.charAt(i);
			
		}
		
		if(word.equals(reversed))
		{
			System.out.println("Its a palindrome");
			
		}
		else
		{
			System.out.println("Its not a palindrome");
		}

}
}
