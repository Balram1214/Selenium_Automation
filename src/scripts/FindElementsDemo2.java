package scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsDemo2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/add_user.html");

		Thread.sleep(2000);

		List<WebElement> allOption = driver.findElements(By.xpath("//option"));

		System.out.println(allOption.size());

		for (int i = 0; i < allOption.size(); i++) {
			WebElement we = allOption.get(i);
			String text = we.getText();
			System.out.println(text);
		}

		Thread.sleep(2000);
		driver.close();

	}

}
