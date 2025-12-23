package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class utilities {

	public static void main(String[] args) {

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("autofill.profile_enabled", false);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);

		//another way of finding the x-path(//a[@class='btn btn-default add-to-cart'])[1]
		//div[@class='features_items']//div[@class='productinfo text-center']//p[contains(text(),'Blue Top')]
		
		// 1)JavaScript
		WebElement newLetterCheckbox = driver.findElement(By.id("newsletter"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newLetterCheckbox);
		newLetterCheckbox.click();

		// Retrieves the inner text of the specified element
		WebElement cartElement = driver
				.findElement(By.xpath("//span[@id='empty_cart']//p//b[text()='Cart is empty!']"));

		String Text = ((JavascriptExecutor) driver).executeScript("return arguments[0].innerText;", cartElement)
				.toString();

		// Generated Random Email
		String generatedString = RandomStringUtils.randomAlphabetic(8);
		String randomEmail = generatedString + "@gmail.com";

		// Dynamics Value: Verify success message 'Your order has been placed
		// successfully!'
		WebElement successMessage = driver
				.findElement(By.xpath("//div[text()='You have been successfully subscribed!']"));
		String message = successMessage.getText();
		System.out.println(message);
		Assert.assertTrue(message.contains("You have been successfully subscribed!"));

		// Waits

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement username = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//i[@class='fa fa-user']/following-sibling::b")));
		System.out.println("Username:" + username.getText());

	}

}
