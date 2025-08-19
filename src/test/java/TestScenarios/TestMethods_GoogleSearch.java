package TestScenarios;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Objects.FacebookPage;
import Objects.GoogleSearchPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestMethods_GoogleSearch {

	WebDriver driver;
	GoogleSearchPage gp;
	FacebookPage fp;

	@BeforeTest
	public void beforeTest() {
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("start-maximized");
		options.addArguments("disable-blink-features=AutomationControlled");

		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://www.google.com");

		gp = new GoogleSearchPage(driver);
		fp = new FacebookPage(driver);
	}

	@Test(priority = 1)
	public void searchOperation() {
		if (isCaptchaPresent()) {
			throw new SkipException("CAPTCHA detected. Skipping search test.");
		}

		gp.searchGoogle("facebook");
	}

	@Test(priority = 2, dependsOnMethods = "searchOperation")
	public void clickFacebookLink() {
		if (isCaptchaPresent()) {
			throw new SkipException("CAPTCHA detected. Skipping Facebook link test.");
		}

		gp.clickFacebookLink();
	}

	@Test(priority = 3, dependsOnMethods = "clickFacebookLink")
	public void clickCreateNewAccBtn() {
		System.out.println("Clicking 'Create New Account' button...");
		fp.clickCreateNewAccountBtn();

	}

	@Test(priority = 4, dependsOnMethods = "clickCreateNewAccBtn")
	public void enterCredentials() {
		fp.enterFirstName();
		fp.enterLastName();
	}

	@Test(priority = 5, dependsOnMethods = "enterCredentials")
	public void selectDateOfBirth() {
		fp.selectDOB();
	}

	@Test(priority = 6, dependsOnMethods = "selectDateOfBirth")
	public void selectGender() {
		fp.selectGender();
	}

	@Test(priority = 7, dependsOnMethods = "selectGender")
	public void enterMobileNumber() {
		fp.mobileNumber();
	}

	@Test(priority = 8, dependsOnMethods = "enterMobileNumber")
	public void enterNewPassword() {
		fp.enterPassword();
	}

	@Test(priority = 9, dependsOnMethods = "enterNewPassword")
	public void clickSignup() {
		fp.clickSignupButton();
	}

	@AfterTest
	public void afterTest() {

	}

	// 🔍 CAPTCHA detection helper
	public boolean isCaptchaPresent() {
		String pageSource = driver.getPageSource().toLowerCase();
		return pageSource.contains("our systems have detected unusual traffic") || pageSource.contains("captcha")
				|| pageSource.contains("verify you are human");
	}
}