package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TC07_VerifyTestCasesPage {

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
		System.out.println(title);

		// 4. Click on 'Test Cases' button
		driver.findElement(By.xpath("//a[starts-with(text(),' Test Cases')]")).click();

		// 5. Verify user is navigated to test cases page successfully
		WebElement TestCases = driver.findElement(By.xpath("//b[contains(text(),'Test Cases')]"));
		System.out.println("Is TestCases dispalyed?" + TestCases.isDisplayed());
		System.out.println("TestCases message:" + TestCases.getText());

		driver.quit();
	}

}
