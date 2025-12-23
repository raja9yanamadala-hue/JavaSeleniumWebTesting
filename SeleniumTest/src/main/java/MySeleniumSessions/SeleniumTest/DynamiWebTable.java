package MySeleniumSessions.SeleniumTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DynamiWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new FirefoxDriver();
		System.setProperty("webdriver.gecko.driver","C:\\\\Users\\\\gopal\\\\Downloads\\\\geckodriver-v0.36.0-win32\\\\geckodriver.exe");
		
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table table-striped mt-3']//tr"));
		
		for(int i=1;i<=rows.size();i++)
		{
			
			WebElement coloumn = driver.findElement(By.xpath("//table[@class='table table-striped mt-3']//tr["+i+"]//td[6]")) ;
			
			String value = coloumn.getText();
			
			System.out.println(value);
			
			if(value.equals("Legal"))
			{
				System.out.println("We are in right direction");
				
				break;
			}
			
		}
		
		
		System.out.println(driver.getCurrentUrl());
		
		driver.close();

	}
	
	

}
