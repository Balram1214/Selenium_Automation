package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/add_user.html");

		Thread.sleep(2000);

		Actions act = new Actions(driver);

		WebElement username = driver.findElement(By.xpath("//input[@id='username']"));

		act.contextClick(username).build().perform();

		Thread.sleep(4000);

		driver.close();


	}

}
