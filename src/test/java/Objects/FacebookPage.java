package Objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FacebookPage {

	// Webdriver initialization
	WebDriver driver;

	public FacebookPage(WebDriver driver) {

		this.driver = driver;

	}

	// Elements of the page.
	By createNewAccount = By.xpath("(//a[@href='/r.php?entry_point=login']/ancestor::div)[10]/a");
	By firstName = By.xpath("//input[@name='firstname']");
	By lastName = By.xpath("//input[@name='lastname']");
	By day = By.id("day");
	By month = By.id("month");
	By year = By.id("year");
	By gender = By.xpath("//input[@value='2']");
	By mobileNumber = By.xpath("//input[@name='reg_email__']");
	By newPassword = By.id("password_step_input");
	By signupBtn = By.xpath("(//button[text()='Sign Up'])[1]");

	// Action methods
	
	public void clickCreateNewAccountBtn() {
		driver.findElement(createNewAccount).click();
	}
	public void enterFirstName() {
		driver.findElement(firstName).sendKeys("Arup");
	}

	public void enterLastName() {
		driver.findElement(lastName).sendKeys("Mishra");
	}

	public void selectDOB() {
	    Select selDay = new Select(driver.findElement(day));
	    selDay.selectByValue("31");

	    Select selMonth = new Select(driver.findElement(month));
	    selMonth.selectByValue("10");

	    Select selYear = new Select(driver.findElement(year));
	    selYear.selectByValue("1994");
	}
	public void selectGender() {
		driver.findElement(gender).click();
	}

	public void mobileNumber() {
	    driver.findElement(mobileNumber).sendKeys("9876543210");
	}
	
	public void enterPassword() {
	    driver.findElement(newPassword).sendKeys("Djpsd@636261");
	}

	public void clickSignupButton() {
		driver.findElement(signupBtn).click();
	}

}
