package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class WebElementMethodsDemo {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Selenium_Home\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///D:/Selenium_Home/OfflineWebsite/pages/examples/add_user.html");

		Thread.sleep(2000);

		WebElement usernameTextBox = driver.findElement(By.xpath("//input[@id='username']"));

		usernameTextBox.sendKeys("Balram1214");

		Thread.sleep(2000);

		usernameTextBox.clear();

		Thread.sleep(2000);

		usernameTextBox.sendKeys("Balram");

		String tagName = usernameTextBox.getTagName();
		System.out.println("username element tagname is : " + tagName);

		String attributeName = usernameTextBox.getAttribute("placeholder");

		System.out.println("username element attribute is : " + attributeName);

		Thread.sleep(2000);

		WebElement mobileTextBox = driver.findElement(By.xpath("//input[@id='mobile']"));

		System.out.println(mobileTextBox.isDisplayed());

		if (mobileTextBox.isDisplayed()) {
			mobileTextBox.sendKeys("7499774641");
		}

		Thread.sleep(2000);

		WebElement emailTextBox = driver.findElement(By.xpath("//input[@id='email']"));

		System.out.println(emailTextBox.isEnabled());

		if (emailTextBox.isEnabled()) {
			emailTextBox.sendKeys("balram@gmail.com");

		}

		Thread.sleep(2000);

		WebElement maleRadioButton = driver.findElement(By.xpath("//input[@id='Male']"));

		System.out.println(maleRadioButton.isSelected());

		if (!maleRadioButton.isSelected()) {
			maleRadioButton.click();
		}

		WebElement stateDropDown = driver.findElement(By.tagName("select"));
		Select obj = new Select(stateDropDown);

		Thread.sleep(2000);

		obj.selectByVisibleText("Maharashtra");

		Thread.sleep(2000);

		WebElement passwordTextBox = driver.findElement(By.xpath("//input[@id='password']"));
		passwordTextBox.sendKeys("12345");

		Thread.sleep(2000);

		WebElement submitButton = driver.findElement(By.xpath("//button[@id='submit']"));
		submitButton.submit();

		Thread.sleep(2000);
		driver.close();

	}

}
