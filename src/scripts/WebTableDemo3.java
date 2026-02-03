package scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableDemo3 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/users.html");

		Thread.sleep(2000);

		List<WebElement> allRows = driver.findElements(By.xpath("//table/tbody/tr"));

		for (int i = 2; i <= allRows.size(); i++) {
			
			List<WebElement> allColumns = driver.findElements(By.xpath("//table/tbody/tr[" + i + "]/td"));
			for (int j = 1; j <= allColumns.size(); j++) {
				WebElement value = driver.findElement(By.xpath("//table/tbody/tr[" + i + "]/td[" + j + "]"));
				String text = value.getText();
				System.out.print(text + " | ");
			}
			System.out.println();
		}

		Thread.sleep(3000);

		driver.close();
	}

}
