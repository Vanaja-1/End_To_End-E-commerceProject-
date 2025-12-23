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

public class TC12_AddProductsInCart {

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

		// 5. Hover over first product and click 'Add to cart'
		WebElement addToCart1 = driver.findElement(By.xpath(
				"//body/section/div[@class='container']/div[@class='row']/div[@class='col-sm-9 padding-right']/div[@class='features_items']/div[2]/div[1]/div[1]/div[1]/a[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCart1);
		addToCart1.click();
		String price1 = driver
				.findElement(
						By.xpath("//body[1]/section[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/h2[1]"))
				.getText();
		System.out.println(price1);
		String model1 = driver.findElement(By.xpath(
				"//div[@class='features_items']//div[@class='productinfo text-center']//p[contains(text(),'Blue Top')]"))
				.getText();
		System.out.println(model1);

		// 6. Click 'Continue Shopping' button
		driver.findElement(By.xpath("//button[text( )='Continue Shopping']")).click();

		// 7. Hover over second product and click 'Add to cart'
		WebElement addToCart2 = driver.findElement(By.xpath(
				"//body/section/div[@class='container']/div[@class='row']/div[@class='col-sm-9 padding-right']/div[@class='features_items']/div[3]/div[1]/div[1]/div[1]/a[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCart2);
		addToCart2.click();
		String price2 = driver.findElement(By.xpath(
				"//body/section/div[@class='container']/div[@class='row']/div[@class='col-sm-9 padding-right']/div[@class='features_items']/div[3]/div[1]/div[1]/div[1]/h2[1]"))
				.getText();
		System.out.println(price2);
		String model2 = driver.findElement(By.xpath(
				"//div[@class='features_items']//div[@class='productinfo text-center']//p[contains(text(),'Men Tshirt')]"))
				.getText();
		System.out.println(model2);

		// 8. Click 'View Cart' button
		driver.findElement(By.xpath("//u[text()='View Cart']")).click();

		// 9. Verify both products are added to Cart
		WebElement blueTop = driver.findElement(By.xpath("//a[normalize-space()='Blue Top']"));
		Assert.assertTrue(blueTop.isDisplayed());

		WebElement menTshirt = driver.findElement(By.xpath("//a[normalize-space()='Men Tshirt']"));
		Assert.assertTrue(menTshirt.isDisplayed());

		// 10. Verify their prices, quantity and total price
		// verify their prices
		Assert.assertEquals(price1, "Rs. 500");
		Assert.assertEquals(price2, "Rs. 400");
		// verify their items
		Assert.assertEquals(model1, "Blue Top");
		Assert.assertEquals(model2, "Men Tshirt");

		WebElement quantity = driver
				.findElement(By.xpath("//tr[@id='product-1']//button[@class='disabled'][normalize-space()='1']"));
		Assert.assertTrue(quantity.isEnabled());
		WebElement totalPrice1 = driver
				.findElement(By.xpath("//p[@class='cart_total_price'][normalize-space()='Rs. 500']"));
		WebElement totalPrice2 = driver
				.findElement(By.xpath("//p[@class='cart_total_price'][normalize-space()='Rs. 400']"));
		String totalItemPrice1 = totalPrice1.getText();
		String totalItemPrice2 = totalPrice2.getText();

		Assert.assertEquals(price1, totalItemPrice1);
		Assert.assertEquals(price2, totalItemPrice2);

		driver.quit();

	}

}
