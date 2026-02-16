package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Collection;
import pages.LoginPage;
import utils.DriverManager;

public class CollectionSteps 
{
	private Collection collection;

    @When("user navigates to Collection page")
    public void user_navigates_to_collection_page() {
        collection = new Collection(DriverManager.getDriver());
        collection.clickcol();
    }

    @And("user selects collection practice name")
    public void user_selects_practice_name() throws InterruptedException {
        collection.practicename();
    }

    @And("user enters patient name")
    public void user_enters_patient_name() {
        collection.patientname();
    }

    @And("user selects payor type")
    public void user_selects_payor_type() {
        collection.payortype();
    }

    @And("user selects payment type")
    public void user_selects_payment_type() {
        collection.paymenttype();
    }
    @And("user click payment from")
    public void user_selects_payment_from() {
        collection.paymenfrom();
    }

    @And("user selects payment method")
    public void user_selects_payment_method() {
        collection.paymentmethod();
    }

    @And("user clicks search button")
    public void user_clicks_search_button() {
        collection.searchBtn();
    }

    @And("user clicks All button")
    public void user_clicks_all_button() {
        collection.AllBtn();
    }

    @Then("user clicks View button")
    public void user_clicks_view_button() {
        collection.clickviewBtn();
    }
}
