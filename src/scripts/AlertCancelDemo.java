package scripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertCancelDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demo.guru99.com/test/delete_customer.php");

		Thread.sleep(2000);

		WebElement textBox = driver.findElement(By.xpath("//input[@name='cusid']"));
		textBox.sendKeys("123");

		Thread.sleep(2000);

		WebElement submitButton = driver.findElement(By.xpath("//input[@type='submit']"));
		submitButton.click();

		Thread.sleep(2000);
		Alert al = driver.switchTo().alert();

		Thread.sleep(2000);
		String text = al.getText();

		System.out.println(text);
		Thread.sleep(2000);
		
		al.dismiss();

		System.out.println("Completed");

		driver.close();

	}

}
