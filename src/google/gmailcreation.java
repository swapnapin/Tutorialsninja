package google;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class gmailcreation {

	
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {

		driver = new EdgeDriver();
		
      driver.get("https://www.google.com/");
      driver.findElement(By.linkText("Sign in")).click();
      driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[3]/div/div[2]/div/div/div[1]/div/button/span")).click();
    
      
      driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[3]/div/div[2]/div/div/div[2]/div/ul/li[1]/span[3]")).click();
      
      
      driver.findElement(By.name("firstName")).sendKeys("pradyuntejpython");
      driver.findElement(By.name("lastName")).sendKeys("reddy");
      driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[3]/div/div/div/div/button/span")).click();
     
      //driver.switchTo().alert().dismiss();
       
      Thread.sleep(5);
    driver.manage().window().maximize();
    driver.navigate();
    
    
    Select Monthname =new Select(driver.findElement(By.id("month")));
    Monthname.selectByVisibleText("July");
    
    
      /*WebElement dropdown = driver.findElement(By.id("month"));
      
      
    	Select month = new Select(dropdown);
    	month.selectByVisibleText("July");
    	//month.selectByValue("7"); */
    	
    	
    	      
    		driver.findElement(By.id("day")).sendKeys("23");
    		
      
    		driver.findElement(By.id("year")).sendKeys("2012");
    		
      driver.findElement(By.id("gender")).sendKeys("Male");
      driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[3]/div/div/div/div/button/span")).click();
   }
}
   