package Objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class GoogleSearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By searchBox = By.name("q");
    By searchBtn = By.xpath("(//input[@name='btnK'])[1]");
    By facebookLink = By.xpath("(//h3[contains(text(),'Facebook')]/ancestor::a)[1]");

    public void searchGoogle(String searchInput) {
        try {
            WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

            for (char c : searchInput.toCharArray()) {
                box.sendKeys(Character.toString(c));
                Thread.sleep(100); // simulate typing
            }

            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
            button.click();

            wait.until(ExpectedConditions.titleContains(searchInput));

        } catch (Exception e) {
            throw new RuntimeException("Search failed: " + e.getMessage());
        }
    }



    public void clickFacebookLink() {
        try {
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(facebookLink));
            link.click();

            // Optional: Assert Facebook page is loaded
            wait.until(ExpectedConditions.urlContains("facebook.com"));

        } catch (Exception e) {
            throw new RuntimeException("Clicking Facebook link failed: " + e.getMessage());
        }
    }
}