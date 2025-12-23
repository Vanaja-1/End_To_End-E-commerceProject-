package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC03_LoginUserWithIncorrectEmailAndPassword {

	public static void main(String[] args) {

		// 1. Launch browser
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();
		// 2. Navigate to url 'http://automationexercise.com'
		driver.get("https://automationexercise.com/");

		driver.findElement(By.xpath("//p[text()='Consent']")).click();

		// 3. Verify that home page is visible successfully
		boolean logo = driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
		System.out.println("Is logo displayed?: " + logo);

		String title = driver.getTitle();
		System.out.println(title);

		// 4. Click on 'Signup / Login' button
		driver.findElement(By.xpath("//a[@href='/login']")).click();

		// 5. Verify 'Login to your account' is visible
		boolean login = driver.findElement(By.xpath("//h2[text()='Login to your account']")).isDisplayed();
		System.out.println("Is login to your account displayed ?:" + login);

		// 6. Enter correct email address and password
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("JikhHRLL@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Test@1234");

		// 7. Click 'login' button
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

		// 8. Verify error 'Your email or password is incorrect!' is visible
		WebElement incorrectEntries = driver
				.findElement(By.xpath("//p[text()='Your email or password is incorrect!']"));

		System.out.println("Is Incorrect email or password message displayed?" + incorrectEntries.isDisplayed());
		System.out.println("Incorrect email or password Text: " + incorrectEntries.getText());

		driver.quit();

	}

}
