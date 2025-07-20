package basicjava;

import java.util.Scanner;

public class readfromconsole {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String s= sc.nextLine();
		System.out.println("your entered string :" + s);
		
		
		sc.close();
		
		
		// TODO Auto-generated method stub

	}

}
