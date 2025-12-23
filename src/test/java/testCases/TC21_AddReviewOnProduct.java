package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TC21_AddReviewOnProduct 
{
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

		// Verify that home page is visible successfully
		boolean logo = driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
		System.out.println("Is logo dispalyed?: " + logo);

		String title = driver.getTitle();
		System.out.println("Title:" + title);

		// 3. Click on 'Products' button
		driver.findElement(By.xpath("//a[@href='/products']")).click();

		// 4. Verify user is navigated to ALL PRODUCTS page successfully
		WebElement allProducts=driver.findElement(By.xpath("//h2[normalize-space()='All Products']"));
		System.out.println("Is allProducts displayed?:" + allProducts.isDisplayed());
		System.out.println("allProducts Text:" + allProducts.getText());

		//5. Click on 'View Product' button
		WebElement scrolldown=driver.findElement(By.xpath("(//i[@class='fa fa-plus-square'])[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", scrolldown);
		scrolldown.click();
		
		//6. Verify 'Write Your Review' is visible
		WebElement message=driver.findElement(By.xpath("//a[normalize-space()='Write Your Review']"));
		System.out.println("Is message displayed?:"+message.isDisplayed());
		System.out.println("Message Text:"+message.getText());
		
		//7. Enter name, email and review
		driver.findElement(By.id("name")).sendKeys("banu");
		driver.findElement(By.id("email")).sendKeys("abc1@gamil.com");
		driver.findElement(By.id("review")).sendKeys("nice dress");
		
		//8. Click 'Submit' button
		driver.findElement(By.id("button-review")).click();
		
		//9. Verify success message 'Thank you for your review.'
		WebElement successMessage=driver.findElement(By.xpath("//div[@class='col-md-12 form-group']//div[@class='alert-success alert']"));
		System.out.println("Is successMessage displayed?:"+successMessage.isDisplayed());
		System.out.println("successMessage Text:"+successMessage.getText());
		
		driver.quit();
		
		
}
}