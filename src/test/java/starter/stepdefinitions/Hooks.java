package starter.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Managed
    WebDriver driver;

    @Before
    public void setUp() {
        // Maximize browser window for consistent element visibility
        if (driver != null) {
            driver.manage().window().maximize();
        }
    }

    @After
    public void tearDown() {
        // Clear cookies after each scenario to ensure test isolation
        if (driver != null) {
            driver.manage().deleteAllCookies();
        }
    }
}
