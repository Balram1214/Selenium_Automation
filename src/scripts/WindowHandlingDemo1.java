package scripts;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingDemo1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demo.guru99.com/popup.php");

		Thread.sleep(2000);

		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);

		Thread.sleep(2000);

		WebElement clickHereText = driver.findElement(By.xpath("//a[text()='Click Here']"));
		clickHereText.click();

		Set<String> childWindows = driver.getWindowHandles();

		Iterator itr = childWindows.iterator();

		while (itr.hasNext()) {
			String cwindow = (String) itr.next();
			System.out.println(cwindow);
			if (!parentWindow.equalsIgnoreCase(cwindow)) {
				driver.switchTo().window(cwindow);
				WebElement emailInput = driver.findElement(By.xpath("//input[@name='emailid']"));
				emailInput.sendKeys("balram@gmail.com");
				Thread.sleep(4000);
				driver.close();
				Thread.sleep(4000);

			}

		}
		driver.switchTo().window(parentWindow);
		Thread.sleep(2000);
		driver.close();

	}

}
