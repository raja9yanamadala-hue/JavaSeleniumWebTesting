package MySeleniumSessions.SeleniumTest;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Sample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new FirefoxDriver();

		System.setProperty("webdriver.gecko.driver",
				"C:\\Users\\gopal\\Downloads\\geckodriver-v0.36.0-win32\\geckodriver.exe");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://artoftesting.com");
		
		
		WebElement element = driver.findElement(By.xpath("//*[@id=\"menu-item-604\"]/a"));
		element.click();
		
		Thread.sleep(5000);
		System.out.println("gopal ");
		
		driver.quit();

	}

}
