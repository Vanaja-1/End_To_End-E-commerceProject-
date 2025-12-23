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

public class TC19_ViewAndCartBrandProducts {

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

		// 4. Verify that Brands are visible on left side bar
		WebElement titleOfBrand = driver.findElement(By.xpath("//h2[normalize-space()='Brands']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", titleOfBrand);
		System.out.println("Is titleOfBrand displayed?:" + titleOfBrand.isDisplayed());
		System.out.println("BrandTitle Text:" + titleOfBrand.getText());

		// 5. Click on any brand name
		driver.findElement(By.xpath("//a[@href='/brand_products/H&M']")).click();

		// 6. Verify that user is navigated to brand page and brand products are displayed
		WebElement brandPageOfHandM = driver.findElement(By.xpath("//h2[normalize-space()='Brand - H&M Products']"));
		System.out.println("Is brandPage displayed?:" + brandPageOfHandM.isDisplayed());
		System.out.println("BrandPageOfH&M Text:" + brandPageOfHandM.getText());

		List<WebElement>products=driver.findElements(By.xpath("//div[@class='productinfo text-center']"));
		System.out.println("Products size:"+products.size());
		
		for(int i=0;i<products.size();i++)
		{
			System.out.println(products.get(i).getText());
		}
		
		// Navigate back to previous page
		driver.navigate().back();

		// 7. On left side bar, click on any other brand link
		driver.findElement(By.xpath("//a[@href='/brand_products/Babyhug']")).click();

		// 8. Verify that user is navigated to that brand page and can see products
		WebElement brandPageOfBabyHug = driver
				.findElement(By.xpath("//h2[normalize-space()='Brand - Babyhug Products']"));
		System.out.println("Is brandPage displayed?:" + brandPageOfBabyHug.isDisplayed());
		System.out.println("BrandPage Text:" + brandPageOfBabyHug.getText());

	    driver.quit();
	}

}
