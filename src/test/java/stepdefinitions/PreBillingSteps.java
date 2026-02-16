package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.PreBilling;
import utils.DriverManager;

public class PreBillingSteps 
{
	PreBilling preBilling;
	

    @When("user navigates to prebilling")
    public void user_navigates_to_prebilling() throws InterruptedException {
        preBilling = new PreBilling(DriverManager.getDriver());
        preBilling.clickpre();
    }

    @And("user selects Prebilling practice name")
    public void user_selects_practice_name() throws InterruptedException {
        preBilling.practicename();
    }

    @And("user selects service location")
    public void user_selects_service_location() {
        preBilling.serviceLocation();
    }
    @And("user Clear prebilling DOS Field")
    public void user_clear_datefrom() {
        preBilling.datefrom();
    }

    @And("user clicks search")
    public void user_clicks_search() throws InterruptedException {
        preBilling.search();
    }
}
