package scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstClass {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/index.html");

		Thread.sleep(4000);

		String title = driver.getTitle();
		System.out.println(title);

		System.out.println(driver.getCurrentUrl());

		String source = driver.getPageSource();
		System.out.println(source);

		Thread.sleep(2000);

		driver.close();

	}

}
