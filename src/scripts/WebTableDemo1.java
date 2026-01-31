package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableDemo1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/users.html");

		Thread.sleep(2000);

		WebElement tValue = driver.findElement(By.xpath("//table/tbody/tr[2]/td[3]"));

		String value = tValue.getText();

		System.out.println(value);

		Thread.sleep(2000);

		driver.close();

	}

}
