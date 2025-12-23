package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TC09_SearchProduct {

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

		// 4. Click on 'Products' button
		driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();

		// 5. Verify user is navigated to ALL PRODUCTS page successfully
		WebElement allProductPage = driver.findElement(By.xpath("//h2[text()='All Products']"));
		System.out.println("Is user navigated to ALL PRODUCTS page successfully:" + allProductPage.isDisplayed());
		System.out.println("allProductPage text:" + allProductPage.getText());

		// 6. Enter product name in search input and click search button
		driver.findElement(By.id("search_product")).sendKeys("top");
		driver.findElement(By.id("submit_search")).click();

		// 7. Verify 'SEARCHED PRODUCTS' is visible
		List<WebElement> Products = driver.findElements(By.xpath("//div[@class='col-sm-4']"));
		System.out.println("No.of searched products:" + Products.size());

		// 8. Verify all the products related to search are visible

		int searchedproducts = Products.size();
		for (WebElement singleProduct : Products) {
			System.out.println(singleProduct.getText());
			String Item = singleProduct.getText();
			if (Item.contains("Top")) {
				System.out.println("All the products are Tops");
			}
		}

		driver.quit();
	}
}
