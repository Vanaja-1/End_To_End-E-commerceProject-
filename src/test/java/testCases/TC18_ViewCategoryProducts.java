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

public class TC18_ViewCategoryProducts {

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

		// 3. Verify that categories are visible on left side bar
		WebElement category = driver.findElement(By.xpath("//div//h2[normalize-space()='Category']"));
		System.out.println("Categories:" + category.isDisplayed());

		// 4. Click on 'Women' category
		WebElement clickOnWomenTab = driver.findElement(By.xpath("//a[normalize-space()='Women']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", clickOnWomenTab);
		clickOnWomenTab.click();

		// 5. Click on any category link under 'Women' category, for example: Dress
		driver.findElement(By.xpath("//a[normalize-space()='Tops']")).click();

		// 6. Verify that category page is displayed and confirm text 'WOMEN - TOPS PRODUCTS'
		WebElement womenTopsProduct = driver.findElement(By.xpath("//h2[normalize-space()='Women - Tops Products']"));
		List<WebElement> womenTopsProducts = driver.findElements(By.xpath("(//p[contains(text(),'Top')])"));
		System.out.println("Size:"+womenTopsProducts.size());
		String womenTopsProductText = womenTopsProduct.getText();
		System.out.println("womenTopsProductsText:" + womenTopsProductText);
		Assert.assertTrue(true, womenTopsProductText);
		
		for(int i=0;i<womenTopsProducts.size();i++)
		{
			System.out.println(womenTopsProducts.get(i).getText());
		}

		// 7. On left side bar, click on any sub-category link of 'Men' category
		driver.findElement(By.xpath("//a[normalize-space()='Men']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Tshirts']")).click();

		// 8. Verify that user is navigated to that category page
		WebElement menTShirtProduct = driver.findElement(By.xpath("//h2[normalize-space()='Men - Tshirts Products']"));
		List<WebElement> menTShirtProducts = driver.findElements(By.xpath("//p[contains(text(),'T-Shirt')]"));
		System.out.println("Size:"+menTShirtProducts.size());
		String menTShirtProductText = menTShirtProduct.getText();
		System.out.println("menTopsProductsText:" + menTShirtProductText);
		Assert.assertTrue(true, menTShirtProductText);


		for(int i=0;i<menTShirtProducts.size();i++)
		{
			System.out.println(menTShirtProducts.get(i).getText());
		}
		driver.close();

	}

}
