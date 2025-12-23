package testCases;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC06_ContactUsForm {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();

		// Disable the "Chrome is being controlled by automated test software" infobar
		options.addArguments("--disable-notifications");

		// 1. Launch browser
		WebDriver driver = new ChromeDriver(options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();
		// 2. Navigate to url 'http://automationexercise.com'
		driver.get("https://automationexercise.com/");

		driver.findElement(By.xpath("//p[text()='Consent']")).click();

		// 3. Verify that home page is visible successfully
		boolean logo = driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
		System.out.println("Is logo displayed?: " + logo);

		String title = driver.getTitle();
		System.out.println(title);

		// 4. Click on 'Contact Us' button
		driver.findElement(By.xpath("//a[@href='/contact_us']")).click();

		// 5. Verify 'GET IN TOUCH' is visible
		WebElement getInTouchMessage = driver.findElement(By.xpath("//h2[text()='Get In Touch']"));
		System.out.println(getInTouchMessage.isDisplayed());
		System.out.println(getInTouchMessage.getText());

		// 6. Enter name, email, subject and message
		driver.findElement(By.name("name")).sendKeys("Vanaja");
		driver.findElement(By.name("email")).sendKeys("vanau1sri@gmail.com");
		driver.findElement(By.name("subject")).sendKeys("message");
		driver.findElement(By.id("message")).sendKeys("message");
		try {
			// 7. Upload file
			WebElement uploadLink = driver.findElement(By.name("upload_file"));

			uploadLink.sendKeys("/Users/srinivasankam/AutomationPractise/Test1.docx");
		} catch (Exception e) {
			System.out.println("exception");

		}

		// 8. Click 'Submit' button
		WebElement submit = driver.findElement(By.name("submit"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
		submit.click();

		// 9. Click OK button
		Thread.sleep(3000);
		Alert alert = driver.switchTo().alert();
		System.out.println("Message of Alert: " + alert.getText());
		alert.accept();

		// 10. Verify success message 'Success! Your details have been submitted
		// successfully.' is visible
		WebElement successMessage = driver.findElement(By.xpath("//div[@class='status alert alert-success']"));
		System.out.println("Is success Message displayed? :" + successMessage.isDisplayed());
		System.out.println("successMessage is: " + successMessage.getText());
		// 11. Click 'Home' button and verify that landed to home page successfully
		WebElement ClickOnHome = driver.findElement(By.xpath("//span[normalize-space()='Home']"));
		System.out.println("Is click on homepage displayed? :" + ClickOnHome.isDisplayed());
		System.out.println("ClickOnHome Message: " + ClickOnHome.getText());
		ClickOnHome.click();
		// driver.quit();

	}

}
