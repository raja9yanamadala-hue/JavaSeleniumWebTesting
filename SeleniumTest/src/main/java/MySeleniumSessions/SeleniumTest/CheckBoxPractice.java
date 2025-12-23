package MySeleniumSessions.SeleniumTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckBoxPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	https://www.demoqa.com/automation-practice-form
			
		
		WebDriver driver = new FirefoxDriver();
		System.setProperty("webdriver.gecko.driver","C:\\\\Users\\\\gopal\\\\Downloads\\\\geckodriver-v0.36.0-win32\\\\geckodriver.exe");
		
		driver.get("https://demoqa.com/automation-practice-form");
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		WebElement element =  driver.findElement(By.cssSelector("input#hobbies-checkbox-1"));
		

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
		
		
		boolean check = element.isSelected();
		
		if(check==true)
		{
			System.out.println("Checkbox is selexted");
		}
		
		driver.quit();

	}

}
