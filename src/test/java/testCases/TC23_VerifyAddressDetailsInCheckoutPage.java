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

public class TC23_VerifyAddressDetailsInCheckoutPage {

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

				// 5. Fill all details in Signup and create account
				boolean signUpText = driver.findElement(By.xpath("//h2[text()='New User Signup!']")).isDisplayed();
				System.out.println("Is text displayed?:" + signUpText);
				System.out.println("Text of New User SignUp: " + driver.getTitle());

				// Enter name and email address
				driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("vanaja");
				// Generated Random Email
				String generatedString = RandomStringUtils.randomAlphabetic(8);
				String randomEmail = generatedString + "@gmail.com";
				// Enter email address
				driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(randomEmail);
				// Click 'Signup' button
				driver.findElement(By.xpath("//button[text()='Signup']")).click();

				// Verify that 'ENTER ACCOUNT INFORMATION' is visible
				String AccountText = driver.findElement(By.xpath("//b[text()='Enter Account Information']")).getText();
				System.out.println("Account infromation:" + AccountText);

				// Fill details: Title, Name, Email, Password, Date of birth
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

				// Select checkbox 'Sign up for our newsletter!'
				WebElement newLetterCheckbox = driver.findElement(By.id("newsletter"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newLetterCheckbox);
				newLetterCheckbox.click();

				// Select checkbox 'Receive special offers from our partners!'
				WebElement specialOffersCheckBox = driver.findElement(By.xpath("//input[@id='optin']"));
				specialOffersCheckBox.click();

				// Fill details: First name, Last name, Company, Address, Address2, Country,
				// State, City, Zipcode, Mobile Number
				WebElement firstNameField=driver.findElement(By.id("first_name"));
				String firstName="vanaja";
				firstNameField.sendKeys(firstName);
				
				WebElement lastNameField=driver.findElement(By.id("last_name"));
				String lastName="Ankam";
				lastNameField.sendKeys(lastName);

				WebElement address1Field=driver.findElement(By.id("address1"));
				String address1="PadmaNagar";
				address1Field.sendKeys(address1);
				
				WebElement address2Field=driver.findElement(By.id("address2"));
				String address2="Nizamabad";
				address2Field.sendKeys(address2);

				WebElement country = driver.findElement(By.id("country"));
				Select selectCountry = new Select(country);
				selectCountry.selectByIndex(0);

				WebElement stateField=driver.findElement(By.id("state"));
				String state="Telangana";
				stateField.sendKeys(state);

				WebElement cityField=driver.findElement(By.id("city"));
				String city="Nizamabad";
			    cityField.sendKeys(city);

				WebElement zipcodeField=driver.findElement(By.id("zipcode"));
				String zipcode="503301";
				zipcodeField.sendKeys(zipcode);

				WebElement mobileNumberField=driver.findElement(By.id("mobile_number"));
				String mobileNumber="9949321582";
				mobileNumberField.sendKeys(mobileNumber);
 
				System.out.println();
				// Click 'Create Account button'
				WebElement createAccount = driver.findElement(By.xpath("//button[@data-qa='create-account']"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createAccount);
				createAccount.click();

				//6. Verify 'ACCOUNT CREATED!' and click 'Continue' button
				boolean AccCreateMessage = driver.findElement(By.xpath("//b[normalize-space()='Account Created!']"))
						.isDisplayed();
				System.out.println("Is Account Created message displayed?" + AccCreateMessage);
				// Click 'Continue' button
				driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();

				// 7. Verify ' Logged in as username' at top

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Wait up to 10 second

				WebElement loggedInMessage = wait
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[10]//a[1]/child::b")));

				String LoggedInAsUsername = loggedInMessage.getText();
				System.out.println("LoggedInAsUsername:" + LoggedInAsUsername);

				//8. Add products to cart
				
				WebElement addProduct =driver.findElement(By.xpath("(//a[@class='btn btn-default add-to-cart'])[1]"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addProduct);
				addProduct.click();
				
				driver.findElement(By.xpath("//button[text()='Continue Shopping']")).click();
				//9. Click 'Cart' button
                WebElement clickOnCart =driver.findElement(By.xpath("//a[@href='/view_cart']//i[@class='fa fa-shopping-cart']"));
				
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", clickOnCart);
				clickOnCart.click();
				
				//10. Verify that cart page is displayed
				System.out.println("Title:" + driver.getTitle());
				
				//11. Click Proceed To Checkout
				driver.findElement(By.xpath("//a[text()='Proceed To Checkout']")).click();
				
				//12. Verify that the delivery address is same address filled at the time registration of account
				 // Capture the delivery address from the page
		        WebElement deliveryAddressNameField = driver.findElement(By.id("//ul[@id='address_delivery']//li[@class='address_address1 address_address2']/preceding-sibling::li[@class='address_firstname address_lastname']"));
		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deliveryAddressNameField);
		       // WebElement deliveryAddress1Field = driver.findElement(By.id("//ul[@id='address_delivery']//li[@class='address_address1 address_address2'][normalize-space()='PadmaNagar']"));
		      //  WebElement deliveryAddress2Field = driver.findElement(By.id("//ul[@id='address_delivery']//li[@class='address_address1 address_address2'][normalize-space()='Nizamabad']"));
		     //   WebElement deliveryCountryField = driver.findElement(By.id("//ul[@id='address_delivery']//li[@class='address_country_name'][normalize-space()='India']"));

		        String deliveryName = deliveryAddressNameField.getText();
		        System.out.println(deliveryName);
		      //  String deliveryAddress1= deliveryAddress1Field.getText();
		      //  String deliveryAddress2 = deliveryAddress2Field.getText();
		     //   String deliveryCountry = deliveryCountryField.getText();

		    //    String deliveryAddress = deliveryName + ", " + deliveryAddress1 + ", " + deliveryAddress2 + ", " + deliveryCountry;

		/*?	//13. Verify that the billing address is same address filled at the time registration of account
		        // Capture the billing address from the page //ul[@id="address_invoice"]//li[text()="Mrs. vanaja Ankam"]
		        WebElement billingAddressNameField = driver.findElement(By.id("//ul[@id='address_invoice']//li[@class='address_firstname address_lastname'][normalize-space()='Mrs. vanaja Ankam']"));
		        WebElement billingAddress1Field = driver.findElement(By.id("//ul[@id='address_invoice']//li[@class='address_address1 address_address2'][normalize-space()='PadmaNagar']"));
		        WebElement billingAddress2Field = driver.findElement(By.id("//ul[@id='address_invoice']//li[@class='address_address1 address_address2'][normalize-space()='Nizamabad']"));
		        WebElement billingCountryField = driver.findElement(By.id("//ul[@id='address_invoice']//li[@class='address_country_name'][normalize-space()='India']"));

		        String billingName = billingAddressNameField.getText();
		        String billingAddress1 = billingAddress1Field.getText();
		        String billingAddress2 = billingAddress2Field .getText();
		        String billingCountry = billingCountryField.getText();

		        String billingAddress = billingName + ", " + billingAddress1 + ", " + billingAddress2 + ", " + billingCountry;
*/
		        // Step 4: Compare the delivery address with the registered address
		        //String registeredAddress = registeredStreet + ", " + registeredCity + ", " + registeredState + ", " + registeredPostalCode;

				//14. Click 'Delete Account' button
				
				//15. Verify 'ACCOUNT DELETED!' and click 'Continue' button
				
				
				
				
				
				
				
	}

}
