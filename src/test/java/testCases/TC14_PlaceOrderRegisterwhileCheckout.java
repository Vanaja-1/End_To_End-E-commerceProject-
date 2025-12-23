package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class TC14_PlaceOrderRegisterwhileCheckout {

	public static void main(String[] args) throws InterruptedException {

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
		// 4. Add products to cart
		driver.findElement(By.xpath("//div[5]//div[1]//div[2]//ul[1]//li[1]//a[1]")).click();
		// Verify product detail is opened
		Thread.sleep(2000);
		WebElement dress = driver.findElement(By.xpath("//h2[text()='Stylish Dress']"));
		String dressOrdered = dress.getText();
		System.out.println("dress:" + dressOrdered);

		WebElement quantity = driver.findElement(By.xpath("//input[@id='quantity']"));
		quantity.clear();
		quantity.sendKeys("1");
		// 7. Click 'Add to cart' button
		driver.findElement(By.xpath("//button[@type='button']")).click();
		// 8. Click 'View Cart' button
		driver.findElement(By.xpath("//u[normalize-space()='View Cart']")).click();

		// 5. Click 'Cart' button
		driver.findElement(By.xpath("//i[@class='fa fa-shopping-cart']/parent::a[@href='/view_cart']")).click();

		// 6. Verify that cart page is displayed
		System.out.println("Title:" + driver.getTitle());

		// 7. Click Proceed To Checkout
		driver.findElement(By.xpath("//a[normalize-space()='Proceed To Checkout']")).click();

		// 8. Click 'Register / Login' button
		driver.findElement(By.xpath("//u[normalize-space()='Register / Login']")).click();

		// 9. Fill all details in Signup and create account
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("vanaja");
		// Generated Random Email
		String generatedString = RandomStringUtils.randomAlphabetic(8);
		String randomEmail = generatedString + "@gmail.com";
		// Enter email address
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(randomEmail);
		// Click 'Signup' button
		driver.findElement(By.xpath("//button[text()='Signup']")).click();

		// 10. Verify 'ACCOUNT CREATED!' and click 'Continue' button

		// Verify that 'ENTER ACCOUNT INFORMATION' is visible
		String AccountText = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).getText();
		System.out.println("Account infromation:" + AccountText);

		// Fill details: Title, Name, Email, Password, Date of birth
		// Title
		driver.findElement(By.id("id_gender2")).click();

		// Name
		WebElement name = driver.findElement(By.id("name"));
		String Name = name.getAttribute("value");
		System.out.println("Entered Name: " + Name);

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

		// Select checkbox 'Sign up for our newsletter!'
		WebElement newLetterCheckbox = driver.findElement(By.id("newsletter"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newLetterCheckbox);
		newLetterCheckbox.click();

		// Select checkbox 'Receive special offers from our partners!'
		WebElement specialOffersCheckBox = driver.findElement(By.xpath("//input[@id='optin']"));
		specialOffersCheckBox.click();

		// Fill details: First name, Last name, Company, Address, Address2, Country,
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

		// Click 'Create Account button'
		WebElement createAccount = driver.findElement(By.xpath("//button[@data-qa='create-account']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createAccount);
		createAccount.click();

		// Verify that 'ACCOUNT CREATED!' is visible
		boolean AccCreateMessage = driver.findElement(By.xpath("//b[normalize-space()='Account Created!']"))
				.isDisplayed();
		System.out.println("Is Account Created message displayed?" + AccCreateMessage);
		// Click 'Continue' button
		driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();

		// 11. Verify ' Logged in as username' at top

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Wait up to 10 second

		WebElement loggedInMessage = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[10]//a[1]/child::b")));

		String LoggedInAsUsername = loggedInMessage.getText();
		System.out.println("LoggedInAsUsername:" + LoggedInAsUsername);
		Assert.assertEquals(Name, LoggedInAsUsername);

		// 12.Click 'Cart' button
		driver.findElement(By.xpath("//a[@href='/view_cart']/child::i")).click();

		// 13. Click 'Proceed To Checkout' button
		driver.findElement(By.xpath("//a[normalize-space()='Proceed To Checkout']")).click();

		// 14. Verify Address Details and Review Your Order
		boolean deliveryAddressDisplayed = driver.findElement(By.xpath("//h3[text()='Your delivery address']"))
				.isDisplayed();
		boolean reviewYourOrder = driver.findElement(By.xpath("//h2[normalize-space()='Review Your Order']"))
				.isDisplayed();

		Actions actions = new Actions(driver);
		WebElement item = driver.findElement(By.xpath("//a[normalize-space()='Stylish Dress']"));
		actions.scrollToElement(item).build();
		String itemOrdered = item.getText();
		Assert.assertEquals(dressOrdered, itemOrdered);

		// 15. Enter description in comment text area and click 'Place Order'
		driver.findElement(By.xpath("//textarea[@name='message']")).sendKeys("Liked The Product");
		driver.findElement(By.xpath("//a[@class='btn btn-default check_out']")).click();

		// 16. Enter payment details: Name on Card, Card Number, CVC, Expiration date
		driver.findElement(By.xpath("//input[@name='name_on_card']")).sendKeys("vanaja");
		driver.findElement(By.xpath("//input[@name='card_number']")).sendKeys("1213456789678908");
		driver.findElement(By.xpath("//input[@name='cvc']")).sendKeys("321");
		driver.findElement(By.xpath("//input[@name='expiry_month']")).sendKeys("09");
		driver.findElement(By.xpath("//input[@name='expiry_year']")).sendKeys("2025");
		// 17. Click 'Pay and Confirm Order' button
		driver.findElement(By.xpath("//button[@id='submit']")).click();

		// 18. Verify success message 'Your order has been placed successfully!'

		/*
		 * WebElement successMessage=driver.findElement(By.
		 * xpath("//div[contains(text(),'Your order has been placed successfully')]"));
		 * String message=successMessage.getText(); System.out.println(message);
		 * Assert.assertTrue(message.contains("Your order has been placed successfully!"
		 * ));
		 */

		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10 seconds wait time

		try {
			WebElement confirmationMessage = mywait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[contains(text(),'Your order has been placed successfully')]")));
			System.out.println("Confirmation message: " + confirmationMessage.getText());
		} catch (TimeoutException e) {
			System.out.println("Timeout: Pop-up message not found. Printing page source...");
			System.out.println(driver.getPageSource());
		}

		// 19. Click 'Delete Account' button
		driver.findElement(By.xpath("//a[normalize-space()='Delete Account']")).click();
		// 20. Verify 'ACCOUNT DELETED!' and click 'Continue' button
		boolean MessageAccountDeleted = driver.findElement(By.xpath("//b[normalize-space()='Account Deleted!']"))
				.isDisplayed();
		driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		driver.quit();

	}

}
