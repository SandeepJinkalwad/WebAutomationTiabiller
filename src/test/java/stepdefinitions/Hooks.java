package stepdefinitions;


import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.ERA;
import pages.PreBilling;
import utils.DriverManager;

public class Hooks {

    @Before
    public void setUp() {
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        DriverManager.setDriver(driver);
    }

    @After
    public void tearDown() {
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            driver.quit();
        }
        DriverManager.unload();
    }
}
