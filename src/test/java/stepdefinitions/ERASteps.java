package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ERA;
import pages.LoginPage;
import utils.DriverManager;

public class ERASteps 
{
	private ERA era;

    @When("user navigates to ERA")
    public void user_navigates_to_era() {
        era = new ERA(DriverManager.getDriver());
        era.clickERA();
    }

    @When("user selects ERA practice name")
    public void user_selects_practice_name1() {
        era.practicename();
    }

    @When("user selects received since")
    public void user_selects_received_since() {
        era.RSince();
    }

    @When("user selects status")
    public void user_selects_status() {
        era.status();
    }

    @When("user clicks search in ERA")
    public void user_clicks_search_in_era() throws InterruptedException {
        era.searchbtn();
    }

    @Then("user views ERA")
    public void user_views_era() {
       // era.nextpage();
        era.clickdetailsBtn();
        era.clickviewBtn();
    }

    @Then("ERA balance should match")
    public void era_balance_should_match() {
        era.verifyERAbalance();
    }

    @Then("paid amount should match")
    public void paid_amount_should_match() {
        era.paidvalue();
    }

    @Then("adjustment amount should match")
    public void adjustment_amount_should_match() {
        era.adjvalue();
    }

    @Then("patient responsibility should match")
    public void patient_responsibility_should_match() {
        era.patientrespon();
    }
}
