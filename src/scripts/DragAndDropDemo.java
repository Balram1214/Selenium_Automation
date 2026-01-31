package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demo.guru99.com/test/drag_drop.html");

		Thread.sleep(2000);

		Actions act = new Actions(driver);

		WebElement textBank = driver.findElement(By.xpath("//a[text()=' BANK ']"));
		WebElement textAccount = driver.findElement(By.xpath("//ol[@id='bank']"));
		Thread.sleep(2000);

		act.dragAndDrop(textBank, textAccount).build().perform();

		Thread.sleep(2000);

		driver.close();

	}

}
