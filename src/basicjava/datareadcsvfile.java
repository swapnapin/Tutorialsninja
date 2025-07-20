package basicjava;
import com.opencsv.CSVReader;
import java.io.FileReader;


public class datareadcsvfile {

	public static void main(String[] args) {
		
		
		String filepath = "F:\\Swapna MIT\\Resumes\\Companies listwaste.csv";
		
		
		
		try (CSVReader reader = new CSVReader(new FileReader(filepath))) {
		{
		
			
			String[] line;
			while((line = reader.readNext()) != null)
				
				
			{
				for ( String cell : line)
				{
					System.out.print( cell + " |");
					
					
					
				}
				System.out.println();
				
			}
		}
			
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		
		
	}


