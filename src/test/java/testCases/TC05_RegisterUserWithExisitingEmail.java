package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TC05_RegisterUserWithExisitingEmail {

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

		// 4. Click on 'Signup / Login' button
		driver.findElement(By.xpath("//a[@href='/login']")).click();

		// 5. Verify 'New User Signup!' is visible
		boolean signUpText = driver.findElement(By.xpath("//h2[text()='New User Signup!']")).isDisplayed();
		System.out.println("Is text displayed?:" + signUpText);
		System.out.println("Text of New User SignUp: " + driver.getTitle());

		// 6. Enter name and already registered email address
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("vanaja");

		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("iXXeAEHq@gmail.com");

		// 7. Click 'Signup' button
		driver.findElement(By.xpath("//button[text()='Signup']")).click();

		// 8. Verify error 'Email Address already exist!' is visible
		WebElement errorMessage = driver
				.findElement(By.xpath("//p[starts-with(text(),'Email Address already exist!')]"));
		System.out.println("Is error message displayed?: " + errorMessage);
		System.out.println("Is error message displayed?: " + errorMessage.getText());

		driver.close();

	}

}
