package basicjava;

public class revname {

	public static void main(String[] args) {
		
		
		
		String name = "swapna";
		String reversed ="";
		
		for (int i = name.length() -1; i >= 0;  i--)

		{
			reversed = reversed + name.charAt(i);
			
			
		}
		
		System.out.println("original:" + name);
		System.out.println("Reversed:" + reversed);
	}

}
