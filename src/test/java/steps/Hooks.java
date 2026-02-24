package steps;

import driver.DriverFactory;
import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before(order = 0)
    public void setUp() {
        WebDriver driver = DriverFactory.initBrowser("chrome");
        DriverManager.setDriver(driver);
    }

    @After(order = 0)
    public void tearDown() {
        DriverManager.getDriver();
    }
}