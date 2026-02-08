package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/** User Registration Form Fields */

	@FindBy(xpath = "//*[@id='loginPanel']/p[2]/a")
	WebElement registerLink;

	@FindBy(id = "customer.firstName")
	WebElement firstName;

	@FindBy(id = "customer.lastName")
	WebElement lastName;

	@FindBy(id = "customer.address.street")
	WebElement address;

	@FindBy(id = "customer.address.city")
	WebElement city;

	@FindBy(id = "customer.address.state")
	WebElement state;

	@FindBy(id = "customer.address.zipCode")
	WebElement zip;

	@FindBy(id = "customer.phoneNumber")
	WebElement phoneNumber;

	@FindBy(id = "customer.ssn")
	WebElement ssn;

	@FindBy(id = "customer.username")
	WebElement username;

	@FindBy(id = "customer.password")
	WebElement password;

	@FindBy(id = "repeatedPassword")
	WebElement confirmPassword;

	@FindBy(xpath = "//input[@value='Register']")
	WebElement registerButton;

	@FindBy(xpath = "//*[contains(text(),'Welcome mayur1234')]")
	WebElement generatedUser;

	@FindBy(xpath = "//*[@id='rightPanel']/p")
	WebElement successMsg;

	public void clickRegisterLink() {
		registerLink.click();
	}

	public void enterFirstName(String value) {
		firstName.sendKeys(value);
	}

	public void enterLastName(String value) {
		lastName.sendKeys(value);
	}

	public void enterAddress(String value) {
		address.sendKeys(value);
	}

	public void enterCity(String value) {
		city.sendKeys(value);
	}

	public void enterState(String value) {
		state.sendKeys(value);
	}

	public void enterZipCode(String value) {
		zip.sendKeys(value);
	}

	public void enterPhoneNumber(String value) {
		phoneNumber.sendKeys(value);
	}

	public void enterSSN(String value) {
		ssn.sendKeys(value);
	}

	public void enterUsername(String value) {
		username.sendKeys(value);
	}

	public void enterPassword(String value) {
		password.sendKeys(value);
	}

	public void enterConfirmPassword(String value) {
		confirmPassword.sendKeys(value);
	}

	public void clickRegisterButton() {
		registerButton.click();
	}

	public String SucessMessage() {
		return successMsg.getText();

	}

	public String usernameCreated(String value) {

		return driver.findElement(By.xpath("//*[contains(text(),'Welcome " + value + "')]")).getText();
	}

}
