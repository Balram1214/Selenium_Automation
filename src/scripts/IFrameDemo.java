package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrameDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demo.guru99.com/test/guru99home/");

		Thread.sleep(2000);

		driver.switchTo().frame("a077aa5e");

		WebElement image = driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));

		image.click();

		Thread.sleep(2000);

		driver.close();

	}

}
