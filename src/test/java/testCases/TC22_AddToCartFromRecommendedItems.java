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

public class TC22_AddToCartFromRecommendedItems {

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

				//3. Scroll to bottom of page
				WebElement bottomElement=driver.findElement(By.xpath("//h2[normalize-space()='recommended items']"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bottomElement);
				
				//4. Verify 'RECOMMENDED ITEMS' are visible
				String text=bottomElement.getText();
				System.out.println(bottomElement.isDisplayed());
				System.out.println(text);
				
				//5. Click on 'Add To Cart' on Recommended product
				WebElement addToCart = driver.findElement(By.xpath("(//a[@class='btn btn-default add-to-cart'])[1]"));
				addToCart.click();
				
				//6. Click on 'View Cart' button
				driver.findElement(By.xpath("//u[normalize-space()='View Cart']")).click();
				
				//7. Verify that product is displayed in cart page
				boolean productIsDisplyed=driver.findElement(By.xpath("//a[normalize-space()='Blue Top']")).isDisplayed();
				System.out.println(productIsDisplyed);
				driver.quit();
	}

}
