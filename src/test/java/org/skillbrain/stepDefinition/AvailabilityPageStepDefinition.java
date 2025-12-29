package org.skillbrain.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.skillbrain.page.AvailabilityPage;
import org.skillbrain.page.LoginPage;
import org.skillbrain.utilities.TestContextSetup;

public class AvailabilityPageStepDefinition {

    private TestContextSetup testContextSetup;
    private LoginPage loginPage;
    private AvailabilityPage availabilityPage;

    public AvailabilityPageStepDefinition(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
        this.loginPage = testContextSetup.pageObjectFactory.getLoginPage();
        this.availabilityPage = testContextSetup.pageObjectFactory.getAvailabilityPage();
    }

    @Given("User logged in")
    public void user_logged_in() {
        loginPage.navigateToLogin();
        loginPage.login();
    }

    @When("Click on Create event")
    public void click_on_create_event() {
        availabilityPage.clickCreateEvent();
    }

    @Then("I fill in event details")
    public void i_fill_in_event_details() {
        availabilityPage.enterEventName("Availability Event");
        availabilityPage.enterStartDate("10-09-2025");
        availabilityPage.enterStartTime("09:00");
        availabilityPage.expandLocationSection();
        availabilityPage.setLocation("Bucharest");
    }

    @And("I click on Create ticket")
    public void i_click_on_create_ticket() {
        availabilityPage.clickCreateTicket();
    }

    @Then("I enter ticket name and ticket price")
    public void i_enter_ticket_name_and_ticket_price() {
        availabilityPage.enterTicketName("Entry ticket");
        availabilityPage.enterTicketPrice("0");
    }

    @And("I click on Ticket configuration")
    public void i_click_on_ticket_configuration() {
        availabilityPage.openTicketConfiguration();
    }

    @And("I click on Availability schedule")
    public void i_click_on_availability_schedule() {
        availabilityPage.openAvailabilitySchedule();
    }

    @Then("I set ticket purchase availability")
    public void i_set_ticket_purchase_availability() {
        availabilityPage.setTicketAvailability("03-09-2025", "07:00", "08-09-2025", "07:00");
    }

    @Then("I click on Save")
    public void i_click_on_save() {
        availabilityPage.clickTicketSave();
    }

    @And("I click on Publish event")
    public void i_click_on_publish_event() {
        availabilityPage.clickPublishEvent();
    }

    @And("I click on Next")
    public void i_click_on_next_variants() {
        availabilityPage.clickNext();
    }

    @And("I click on Next after Save")
    public void i_click_on_next_after_save(){
        availabilityPage.clickNextAfterSave();
    }

    @Then("I click on Next again")
    public void i_click_on_next_again() {
        availabilityPage.clickNextAgain();
    }
}

