package basicjava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

public class loginopen {
	
	static WebDriver driver;
	
	public static void main(String[] args) {

		driver = new EdgeDriver();
		
		driver.get("https://www.google.com/");
		
		
		driver.findElement(By.linkText("Gmail")).click();
		driver.findElement(By.name("identifier")).sendKeys("swapna.pdp@gmail.com");
		
		//driver.findElement(By.id("input")).sendKeys("java tutorials");
		//driver.findElement(By.id("icon")).click();
		
		
		//driver.quit();
		
		
		
		
	}
	

}
