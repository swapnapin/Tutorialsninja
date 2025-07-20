package basicjava;

public class ReverseNumber {

	public static void main(String[] args) {
		
	String str ="apple";
	String reversestr= "";
	
	char strv;
	for(int i=0;i<str.length();i++)
	{
		strv=str.charAt(i);
		reversestr=strv + reversestr;
		
			System.out.println("Reversed str :" + reversestr);
		
		
	}
	}
}