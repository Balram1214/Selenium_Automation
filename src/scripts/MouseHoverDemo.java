package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.amazon.in/");

		Thread.sleep(2000);

		Actions act = new Actions(driver);

		WebElement freshTab = driver.findElement(By.xpath("//a[@data-csa-c-slot-id=\"nav-link-groceries\"]"));

		act.moveToElement(freshTab).build().perform();

		Thread.sleep(4000);

		driver.close();

	}

}
