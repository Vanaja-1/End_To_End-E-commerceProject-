package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class TC13_VerifyProductQuantityInCart {

	public static void main(String[] args) throws InterruptedException {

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

		// 4. Click 'View Product' for any product on home page
		driver.findElement(By.xpath("//div[5]//div[1]//div[2]//ul[1]//li[1]//a[1]")).click();
		// 5. Verify product detail is opened
		Thread.sleep(2000);
		WebElement dress = driver.findElement(By.xpath("//h2[text()='Stylish Dress']"));
		System.out.println("dress:" + dress.getText());
		// 6. Increase quantity to 4
		WebElement quantity = driver.findElement(By.xpath("//input[@id='quantity']"));
		quantity.clear();
		quantity.sendKeys("4");
		// 7. Click 'Add to cart' button
		driver.findElement(By.xpath("//button[@type='button']")).click();
		// 8. Click 'View Cart' button
		driver.findElement(By.xpath("//u[normalize-space()='View Cart']")).click();
		// 9. Verify that product is displayed in cart page with exact quantity
		WebElement quantityOfFour = driver.findElement(By.xpath("//button[normalize-space()='4']"));
		String itemQuantity = quantityOfFour.getText();
		System.out.println(itemQuantity);

		Assert.assertEquals(itemQuantity, "4");
		driver.quit();

	}
}
