package MySeleniumSessions.SeleniumTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AmazonIphonePricesSort {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver = new FirefoxDriver();
		System.setProperty("webdriver.gecko.driver","C:\\\\Users\\\\gopal\\\\Downloads\\\\geckodriver-v0.36.0-win32\\\\geckodriver.exe");
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		WebElement search = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		
		search.sendKeys("iphone12");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		Thread.sleep(5000);
		
		List<WebElement> elements = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		
		List money = new ArrayList();
		for(int i=0;i<elements.size();i++)
		{
			String price = elements.get(i).getText();
			System.out.println(price);
			
			
		  money.add(price);
	
		}
	
		Collections.sort(money); System.out.println("Sorted by money: " + money);
		
	     driver.close();
	}

}
