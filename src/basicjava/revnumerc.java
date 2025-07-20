 package basicjava;

public class revnumerc {

	public static void main(String[] args) {
		
		int num = 849163;
		int answer =  0;
		while (num > 0)
		{
			int lastdgt = num % 10;
			answer = answer * 10 + lastdgt;
			num = num / 10;
						
		}
		

		System.out.println("answer:" + answer);	
	   } 
		
		

	}


