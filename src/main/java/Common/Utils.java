package Common;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Utils {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public Utils() {
        this.driver = DriverManager.getDriver();

        // DO NOT throw exception here
        if (driver != null) {
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            this.actions = new Actions(driver);
            PageFactory.initElements(driver, this);
        }
    }

    public void launchUrl(String url) {
        if (driver == null) {
            throw new RuntimeException("Driver not initialized. Check Hooks.");
        }
        driver.get(url);
    }

    public WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public List<WebElement> findElements(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }
}



