package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC02_LoginUserWithCorrectEmailAndPassword {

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

		// ############################################################
		// 1. Launch browser
		WebDriver driver2 = new ChromeDriver();

		driver2.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver2.manage().window().maximize();
		// 2. Navigate to url 'http://automationexercise.com'
		driver2.get("https://automationexercise.com/");

		driver2.findElement(By.xpath("//p[text()='Consent']")).click();

		// 3. Verify that home page is visible successfully
		boolean logo1 = driver2.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
		System.out.println("Is logo displayed?: " + logo1);

		String title1 = driver2.getTitle();
		System.out.println(title1);

		// 4. Click on 'Signup / Login' button
		driver2.findElement(By.xpath("//a[@href='/login']")).click();

		// 5. Verify 'Login to your account' is visible
		boolean login = driver2.findElement(By.xpath("//h2[text()='Login to your account']")).isDisplayed();
		System.out.println("Is login to your account displayed ?:" + login);

		// 6. Enter correct email address and password
		driver2.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys(randomEmail);
		driver2.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Test@1234");

		// 7. Click 'login' button
		driver2.findElement(By.xpath("//button[@data-qa='login-button']")).click();

		// 8. Verify that 'Logged in as username' is visible
		boolean loggedAsUsername = driver2.findElement(By.xpath("//i[@class='fa fa-user']")).isDisplayed();
		System.out.println("Is login to your account displayed?:" + loggedAsUsername);

		WebDriverWait wait = new WebDriverWait(driver2, Duration.ofSeconds(10));
		WebElement username = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//i[@class='fa fa-user']/following-sibling::b")));
		System.out.println("Username:" + username.getText());

		// 9. Click 'Delete Account' button

		WebElement element = driver2.findElement(By.xpath("//a[normalize-space()='Delete Account']"));
		((JavascriptExecutor) driver2).executeScript("arguments[0].click();", element);

		// 10. Verify that 'ACCOUNT DELETED!' is visible
		boolean AccDeleteMessage = driver2.findElement(By.xpath("//b[normalize-space()='Account Deleted!']"))
				.isDisplayed();
		System.out.println("Is Acccount Deleted message displayed?:" + AccDeleteMessage);

		driver2.quit();

	}

}
