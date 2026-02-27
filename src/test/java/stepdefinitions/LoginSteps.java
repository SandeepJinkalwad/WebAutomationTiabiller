package stepdefinitions;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverManager;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);

        if (!driver.getCurrentUrl().contains("TiaStat")) {
            driver.get("https://tiabilleruat.tiatech.net/login");
        }
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        if (driver.getCurrentUrl().contains("TiaStat")) {
            return; // already logged in
        }

        loginPage.enterUsername("jayrambv2");
        loginPage.enterPassword("Jayaram@54321");
        loginPage.clickLogin();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        Assert.assertTrue(driver.getCurrentUrl().contains("TiaStat"));
    }
}
