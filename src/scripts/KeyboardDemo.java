package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/add_user.html");

		Thread.sleep(2000);

		Actions act = new Actions(driver);

		WebElement username = driver.findElement(By.xpath("//input[@id='username']"));
		username.sendKeys("rajale");

		Thread.sleep(2000);

		act.doubleClick(username).build().perform();

		act.keyDown(Keys.CONTROL).build().perform();
		act.sendKeys("c").build().perform();
		act.keyUp(Keys.CONTROL).build().perform();

		Thread.sleep(2000);

		act.sendKeys(Keys.TAB).build().perform();

		Thread.sleep(2000);

		act.sendKeys("7499774641").build().perform();

		Thread.sleep(2000);

		act.sendKeys(Keys.TAB).build().perform();

		Thread.sleep(2000);

		act.keyDown(Keys.CONTROL).build().perform();
		act.sendKeys("v").build().perform();
		act.keyUp(Keys.CONTROL).build().perform();

		Thread.sleep(4000);

		driver.close();

	}
	
}
