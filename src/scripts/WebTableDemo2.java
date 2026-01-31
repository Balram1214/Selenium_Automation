package scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableDemo2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/users.html");

		Thread.sleep(2000);

		List<WebElement> allTh = driver.findElements(By.xpath("//table/tbody/tr/th"));

		for (int i = 0; i < allTh.size(); i++) {
			WebElement we = allTh.get(i);
			String text = we.getText();
			System.out.print(text + " | ");
		}

		Thread.sleep(2000);

		driver.close();

	}

}
