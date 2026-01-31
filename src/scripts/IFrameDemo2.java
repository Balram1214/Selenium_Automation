package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrameDemo2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

		Thread.sleep(2000);

		driver.switchTo().frame("frm2");

		WebElement textBox = driver.findElement(By.xpath("//input[@placeholder='Enter First Name']"));

		Thread.sleep(2000);

		textBox.sendKeys("Balram");

		driver.navigate().refresh();

		Thread.sleep(2000);

		driver.switchTo().defaultContent();

		Thread.sleep(2000);

		driver.navigate().refresh();

		Thread.sleep(2000);

		driver.close();

	}

}
