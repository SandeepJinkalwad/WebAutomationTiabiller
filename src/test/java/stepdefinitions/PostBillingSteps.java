package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import pages.PostBilling;
import utils.DriverManager;

public class PostBillingSteps 
{
	 PostBilling postBilling;
	

	    @When("user navigates to postbilling")
	    public void user_navigates_to_postbilling() {
	        postBilling = new PostBilling(DriverManager.getDriver());
	        postBilling.clickpost();
	    }

	    @And("user selects postbilling practice name")
	    public void user_selects_postbilling_practice_name() {
	        postBilling.practicename();
	    }

	    @And("user selects postbilling service location")
	    public void user_selects_postbilling_service_location() {
	        postBilling.serviceLocation();
	    }
	    @And("user Clear Date Field")
	    public void user_clear_datefield() {
	        postBilling.datefrom();
	    }


	    @And("user clicks postbilling search")
	    public void user_clicks_postbilling_search() throws InterruptedException {
	        postBilling.search();
	    }
}
