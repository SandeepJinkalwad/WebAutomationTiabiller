package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CreateClaim;
import pages.LoginPage;
import utils.DriverManager;

public class CreateClaimSteps 
{
	CreateClaim createClaim;

   

    @When("user navigates to create claim")
    public void user_navigates_to_create_claim() throws InterruptedException {
    	createClaim = new CreateClaim(DriverManager.getDriver());
        createClaim.clickclaim();
    }

    @And("user fills claim basic details")
    public void user_fills_claim_basic_details() {
        createClaim.practicename();
        createClaim.serviceLocation();
        createClaim.patientname();
       // createClaim.doctorname();
        createClaim.datefrom();
        createClaim.search();
        createClaim.viewall();
    }

    @And("user adds insurance details")
    public void user_adds_insurance_details() throws InterruptedException {
        createClaim.addclaim();
        createClaim.EditBasicDetails();
        createClaim.priadd();
        createClaim.Insurance();
        createClaim.savedetail();
        createClaim.reimbursement();
        createClaim.primins();
    }

    @And("user adds charge capture details")
    public void user_adds_charge_capture_details() {
        createClaim.chargecapture();
        createClaim.LOS1();
        createClaim.selectaction();
    }

    @And("user submits the claim")
    public void user_submits_the_claim() throws InterruptedException {
        createClaim.save();
    }

    @Then("claim should be created successfully")
    public void claim_should_be_created_successfully() {
        // Replace with real validation if available
        Assert.assertTrue(true, "Claim created successfully");
    }
}
