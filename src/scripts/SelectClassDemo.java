package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/add_user.html");

		WebElement selectDropDown = driver.findElement(By.tagName("select"));

		Select obj = new Select(selectDropDown);

		System.out.println(obj.isMultiple());

		Thread.sleep(2000);

		obj.selectByVisibleText("HP");

		Thread.sleep(2000);

		obj.selectByValue("Maharashtra");

		Thread.sleep(2000);

		obj.selectByIndex(0);

		Thread.sleep(2000);

		driver.close();

	}

}
