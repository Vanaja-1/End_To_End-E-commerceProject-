package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class TC10_VerifySubscriptionInHomepage {

	public static void main(String[] args) {

		// 1. Launch browser
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("autofill.profile_enabled", false);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);

		// WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();

		// 2. Navigate to url 'http://automationexercise.com'
		driver.get("https://automationexercise.com/");

		driver.findElement(By.xpath("//p[text()='Consent']")).click();

		// 3. Verify that home page is visible successfully
		boolean logo = driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
		System.out.println("Is user home page visible successfully?: " + logo);

		String title = driver.getTitle();
		System.out.println("Title:" + title);

		// 4. Scroll down to footer
		Actions action = new Actions(driver);
		WebElement footer = driver.findElement(By.xpath("//h2[text()='Subscription']"));
		action.scrollToElement(footer).perform();

		// 5. Verify text 'footer'
		String text = footer.getText();
		System.out.println(text);
		Assert.assertTrue(text.contains("SUBSCRIPTION"));

		// 6. Enter email address in input and click arrow button
		driver.findElement(By.id("susbscribe_email")).sendKeys("Vanu1sri@gmail.com");
		driver.findElement(By.id("subscribe")).click();

		// 7. Verify success message 'You have been successfully subscribed!' is visible
		WebElement successMessage = driver
				.findElement(By.xpath("//div[text()='You have been successfully subscribed!']"));
		String message = successMessage.getText();
		System.out.println(message);
		Assert.assertTrue(message.contains("You have been successfully subscribed!"));

		driver.quit();
	}

}
