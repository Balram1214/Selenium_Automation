package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextDemo {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/index.html");

		Thread.sleep(2000);

		WebElement regLink = driver.findElement(By.linkText("Register a new membership"));
		regLink.click();

		Thread.sleep(2000);

		driver.findElement(By.linkText("I already have a membership")).click();

		Thread.sleep(2000);
		driver.close();

	}

}
