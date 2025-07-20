package basicjava;

import java.util.Scanner;

public class Numberfromuser {

	public static void main(String[] args) {

		int num;
		System.out.println(" Enter number: ");
		Scanner sc= new Scanner(System.in);
		num = sc.nextInt();
		
		System.out.println("Entered integer is: " +num);
		sc.close();

	}

	

}
