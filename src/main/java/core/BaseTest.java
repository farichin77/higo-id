package core;

import core.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        driver.get("https://higo.id/");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
