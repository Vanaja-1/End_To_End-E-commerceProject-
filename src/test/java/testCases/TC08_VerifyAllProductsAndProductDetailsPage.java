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
import org.testng.Assert;

public class TC08_VerifyAllProductsAndProductDetailsPage {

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

		// 6. The products list is visible
		List<WebElement> listOfProudcts = driver.findElements(By.xpath("//div[@class='product-image-wrapper']"));
		System.out.println("listOfProudcts:" + listOfProudcts.size());

		// 7. Click on 'View Product' of first product
		WebElement firstProduct = driver.findElement(By.cssSelector("a[href='/product_details/1']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstProduct);
		firstProduct.click();

		// 8. User is landed to product detail page
		String pageTitle = driver.getTitle();
		System.out.println("Product Title: " + pageTitle);
		Assert.assertTrue(pageTitle.endsWith("Product Details"));

		// 9. Verify that detail detail is visible: product name, category, price,
		// availability, condition, brand
		WebElement productName = driver.findElement(By.xpath("//h2[normalize-space()='Blue Top']"));
		Assert.assertTrue(productName.isDisplayed());
		WebElement category = driver.findElement(By.xpath("//p[text()='Category: Women > Tops']"));
		Assert.assertTrue(category.isDisplayed());
		WebElement price = driver.findElement(By.xpath("//span[text()='Rs. 500']"));
		Assert.assertTrue(price.isDisplayed());
		WebElement availability = driver.findElement(By.xpath("//b[text()='Availability:']"));
		Assert.assertTrue(availability.isDisplayed());
		WebElement condition = driver.findElement(By.xpath("//b[text()='Condition:']"));
		Assert.assertTrue(condition.isDisplayed());
		WebElement brand = driver.findElement(By.xpath("//b[text()='Brand:']"));
		Assert.assertTrue(brand.isDisplayed());

		driver.quit();

	}

}
