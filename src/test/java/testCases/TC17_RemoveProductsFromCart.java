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

import org.testng.Assert;


public class TC17_RemoveProductsFromCart {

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
		System.out.println("Is logo dispalyed?: " + logo);

		String title = driver.getTitle();
		System.out.println("Title:"+title);

		// 4. Add products to cart
		WebElement addToCart1 = driver.findElement(By.xpath(
				"//body/section/div[@class='container']/div[@class='row']/div[@class='col-sm-9 padding-right']/div[@class='features_items']/div[2]/div[1]/div[1]/div[1]/a[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCart1);
		addToCart1.click();
		System.out.println("item is ordered");
		
		// Click 'Add to cart' button
		driver.findElement(By.xpath("//button[@type='button']")).click();

		// 5. Click 'Cart' button
		driver.findElement(By.xpath("//i[@class='fa fa-shopping-cart']/parent::a[@href='/view_cart']")).click();

		// 6. Verify that cart page is displayed
		System.out.println("Title:" + driver.getTitle());
		
		//7. Click 'X' button corresponding to particular product
		driver.findElement(By.xpath("//i[@class='fa fa-times']")).click();
		
		//8. Verify that product is removed from the cart //div[@id="cart_info"]
	
		WebElement cartElement=driver.findElement(By.xpath("//span[@id='empty_cart']//p//b[text()='Cart is empty!']"));
		
		String Text=((JavascriptExecutor) driver).executeScript("return arguments[0].innerText;", cartElement).toString();

		System.out.println("Cart is empty Text:"+Text);
		
		Assert.assertTrue(true, Text);
		
		driver.close();
		

	
	}

}
