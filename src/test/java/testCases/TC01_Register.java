package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC01_Register {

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

		// 6. Enter name and email address
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("vanaja");
		// Generated Random Email
		String generatedString = RandomStringUtils.randomAlphabetic(8);
		String randomEmail = generatedString + "@gmail.com";
		// Enter email address
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(randomEmail);
		// 7. Click 'Signup' button
		driver.findElement(By.xpath("//button[text()='Signup']")).click();

		// 8. Verify that 'ENTER ACCOUNT INFORMATION' is visible
		String AccountText = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).getText();
		System.out.println("Account infromation:" + AccountText);

		// 9. Fill details: Title, Name, Email, Password, Date of birth
		// Title
		driver.findElement(By.id("id_gender2")).click();

		// Name
		WebElement name = driver.findElement(By.id("name"));
		System.out.println("Entered Name: " + name.getAttribute("value"));

		// Email
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		System.out.println("Entered Email: " + email.getAttribute("value"));

		// Password
		driver.findElement(By.id("password")).sendKeys("Test@1234");

		// Date of Birth
		// SelectDate
		WebElement date = driver.findElement(By.id("days"));
		Select selectDate = new Select(date);
		selectDate.selectByIndex(24);
		// SelectMonth
		WebElement month = driver.findElement(By.id("months"));
		Select selectMonth = new Select(month);
		selectMonth.selectByIndex(3);
		// SelectYear
		WebElement year = driver.findElement(By.id("years"));
		Select selectYear = new Select(year);
		selectYear.selectByValue("1985");

		// 10. Select checkbox 'Sign up for our newsletter!'
		WebElement newLetterCheckbox = driver.findElement(By.id("newsletter"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newLetterCheckbox);
		newLetterCheckbox.click();

		// 11. Select checkbox 'Receive special offers from our partners!'
		WebElement specialOffersCheckBox = driver.findElement(By.xpath("//input[@id='optin']"));
		specialOffersCheckBox.click();

		// 12. Fill details: First name, Last name, Company, Address, Address2, Country,
		// State, City, Zipcode, Mobile Number
		driver.findElement(By.id("first_name")).sendKeys("vanaja");
		driver.findElement(By.id("last_name")).sendKeys("Ankam");

		driver.findElement(By.id("address1")).sendKeys("PadmaNagar");
		driver.findElement(By.id("address2")).sendKeys("Nizamabad");

		WebElement country = driver.findElement(By.id("country"));
		Select selectCountry = new Select(country);
		selectCountry.selectByIndex(0);

		driver.findElement(By.id("state")).sendKeys("Telangana");

		driver.findElement(By.id("city")).sendKeys("Nizamabad");

		driver.findElement(By.id("zipcode")).sendKeys("503301");

		driver.findElement(By.id("mobile_number")).sendKeys("9949321582");

		// 13. Click 'Create Account button'
		WebElement createAccount = driver.findElement(By.xpath("//button[@data-qa='create-account']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createAccount);
		createAccount.click();

		// 14. Verify that 'ACCOUNT CREATED!' is visible
		boolean AccCreateMessage = driver.findElement(By.xpath("//b[normalize-space()='Account Created!']"))
				.isDisplayed();
		System.out.println("Is Account Created message displayed?" + AccCreateMessage);

		// 15. Click 'Continue' button
		driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();

		// 16. Verify that 'Logged in as username' is visible
		boolean loggedInAsUsername = driver.findElement(By.xpath("//i[@class='fa fa-user']")).isDisplayed();
		System.out.println("Is logged In As Username displayed?" + loggedInAsUsername);

		// 17. Click 'Delete Account' button
		driver.findElement(By.xpath("//a[@href='/delete_account']")).click();

		// 18. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
		boolean accountDelete = driver.findElement(By.xpath("//h2[@data-qa='account-deleted']")).isDisplayed();
		System.out.println("Is accountDelete message displayed?" + loggedInAsUsername);

		driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		driver.close();

	}

}
