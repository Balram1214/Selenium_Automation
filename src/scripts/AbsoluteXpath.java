package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/index.html");

		Thread.sleep(2000);

		WebElement username = driver.findElement(By.xpath("/html/body/div/div[2]/form/div[1]/input"));
		username.sendKeys("kiran@gmail.com");

		Thread.sleep(2000);
		driver.close();

	}

}
