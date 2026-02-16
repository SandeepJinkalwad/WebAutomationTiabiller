package stepdefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import pages.LoginPage;
import utils.DriverManager;

public class CommonLoginSteps {

    @Given("user is logged into the application")
    public void user_is_logged_into_the_application() {

        WebDriver driver = DriverManager.getDriver();
        driver.get("https://tiabilleruat.tiatech.net/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("username", "password");
    }
}
