package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import pages.LoginPage;
import utils.DriverManager;

public class Hooks {

   
    @BeforeAll
    public static void globalSetup() {
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        DriverManager.setDriver(driver);

        // 🔐 LOGIN ONCE
        driver.get("https://tiabilleruat.tiatech.net/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("jayrambv2");
        loginPage.enterPassword("Jayaram@54321");
        loginPage.clickLogin();
    }

    @AfterAll
    public static void globalTearDown() {
        if (DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit();
            DriverManager.unload();
        }
    }
}
