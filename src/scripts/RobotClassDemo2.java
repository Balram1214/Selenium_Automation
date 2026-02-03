package scripts;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotClassDemo2 {

	public static void main(String[] args) throws InterruptedException, AWTException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://blueimp.github.io/jQuery-File-Upload/");

		Thread.sleep(2000);

		Robot robot = new Robot();

		WebElement addFileButton = driver.findElement(By.xpath("//span[@class='btn btn-success fileinput-button']"));

		addFileButton.click();

		Thread.sleep(2000);

		StringSelection sSelect = new StringSelection("D:\\Software_Testing\\Manual_Testing\\ManualTesting_Day1.txt");

		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sSelect, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);

		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(4000);

		driver.close();
	}

}
