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

public class TC20_SearchProductsAndVerifyCartAfterLogin {

	/**
	 * @param args
	 * @throws InterruptedException
	 */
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

				//5. Enter product name in search input and click search button
				driver.findElement(By.id("search_product")).sendKeys("dress");
				driver.findElement(By.id("submit_search")).click();
				
				//6. Verify 'SEARCHED PRODUCTS' is visible
				driver.findElement(By.xpath("//h2[normalize-space()='Searched Products']")).isDisplayed();
				
				//7. Verify all the products related to search are visible
				System.out.println("Verified all the products are Dress:"+driver.getCurrentUrl());
				
				//8. Add those products to cart
				
				WebElement product = driver.findElement(By.xpath("(//a[@class='btn btn-default add-to-cart'])[1]"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);
				product.click();
				Thread.sleep(1000);
				driver.findElement(By.xpath("//button[normalize-space()='Continue Shopping']")).click();
				
				//9. Click 'Cart' button and verify that products are visible in cart
				driver.findElement(By.xpath("//a[normalize-space()='Cart']//i[@class='fa fa-shopping-cart']")).click();
				WebElement dress=driver.findElement(By.xpath("//a[normalize-space()='Sleeveless Dress']"));
				System.out.println("Is dress product displayed?:" + dress.isDisplayed());
				String Dress=dress.getText();
				System.out.println("dress Text:" + dress.getText());

				//10. Click 'Signup / Login' button and submit login details
				driver.findElement(By.xpath("//i[@class='fa fa-lock']")).click();
				//plxcqkNL@gmail.com
				
				// 4. Click on 'Signup / Login' button
				driver.findElement(By.xpath("//a[@href='/login']")).click();

				// 5. Verify 'Login to your account' is visible
				boolean login = driver.findElement(By.xpath("//h2[text()='Login to your account']")).isDisplayed();
				System.out.println("Is login to your account displayed ?:" + login);

				// 6. Enter correct email address and password
				driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("plxcqkNL@gmail.com");
				driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Test@1234");

				// 7. Click 'login' button
				driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

				//11. Again, go to Cart page
				driver.findElement(By.xpath("//a[normalize-space()='Cart']//i[@class='fa fa-shopping-cart']")).click();
				
				//12. Verify that those products are visible in cart after login as well
				WebElement dress1=driver.findElement(By.xpath("//a[normalize-space()='Sleeveless Dress']"));
				System.out.println("Is dress product displayed?:" + dress1.isDisplayed());
				String Dress1=dress1.getText();
				System.out.println("dress Text:" + dress1.getText());
				
				Assert.assertEquals(Dress, Dress1);
				
		driver.quit();
	}

}
