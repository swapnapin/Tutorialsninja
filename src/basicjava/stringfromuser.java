package basicjava;

import java.util.Scanner;

public class stringfromuser {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter string : ");
		System.out.println("enter integer : ");
		System.out.println("enter float : ");
		
		String s1 = sc.nextLine();
		
		System.out.println("given string : " +s1 );
		
		
		int a = sc.nextInt();
		
		System.out.println("given integer : " +a);
		
		float f = sc.nextFloat();
		
		System.out.println("given float : " +f);
		sc.close();
		
	}

}
