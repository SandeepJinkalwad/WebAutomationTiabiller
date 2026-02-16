package stepdefinitions;



import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverManager;

public class LoginSteps 
{
	 
	 LoginPage loginPage = new LoginPage(DriverManager.getDriver());
	 @Given("user is logged into the application")
    public void user_on_login_page() {
    	 WebDriver driver = DriverManager.getDriver();
    	
        driver.get("https://tiabilleruat.tiatech.net/login");
    }

    @When("user enters valid username and password")
    public void enter_credentials() {
        loginPage.enterUsername("jayrambv2");
        loginPage.enterPassword("Jayaram@54321");
    }

    @Then("user should be logged in successfully")
    public void verify_login() {
        loginPage.clickLogin();
        
    }
    @And("user should verify the title")
    public boolean verifyisDashboardDisplayed() {
       return loginPage.isDashboardDisplayed();
        
    }
}
