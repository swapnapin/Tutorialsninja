package basicjava;

import java.util.Scanner;

public class primenumber {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter a number");
		int number = sc.nextInt();
		
		
		boolean isprime = true;
		
		for(int i = 2; i <= number / 2; i++)
		{
			if(number % i ==0)
			{
				isprime = false;
				break;
			}
		}
		
		if(isprime)
		{
			System.out.println(number + "is a prime number");
			
		}
		else
		{
			System.out.println(number + "is not a prime number");
			
		}
	}

}
