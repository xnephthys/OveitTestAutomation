package org.skillbrain.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.skillbrain.page.WhitelistPage;
import org.skillbrain.page.LoginPage;
import org.skillbrain.utilities.TestContextSetup;

public class WhitelistPageStepDefinition {

    private TestContextSetup testContextSetup;
    private LoginPage loginPage;
    private WhitelistPage whitelistPage;

    public WhitelistPageStepDefinition(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
        this.loginPage = testContextSetup.pageObjectFactory.getLoginPage();
        this.whitelistPage = testContextSetup.pageObjectFactory.getEventPage();
    }

    @Given("User is logged in")
    public void user_is_logged_in() {
        loginPage.navigateToLogin();
        loginPage.login();
    }

    @When("I click on Create event")
    public void i_click_on_create_event() {
        whitelistPage.clickCreateEvent();
    }

    @Then("I fill in event name, start date, start time and location")
    public void i_fill_in_event_overview_details() {
        whitelistPage.enterEventName("Whitelist");
        whitelistPage.enterStartDate("25/08/2025");
        whitelistPage.enterStartTime("10:00");
        whitelistPage.expandLocationSection();
        whitelistPage.setLocation("Bucharest");
    }

    @Then("I click on Next in whitelist")
    public void i_click_on_next_in_whitelist() {
        whitelistPage.clickNext();
    }

    @Then("I click on Create ticket in whitelist")
    public void i_click_on_create_ticket_in_whitelist() {
        whitelistPage.clickCreateTicket();
    }

    @Then("I enter ticket name and ticket price for whitelist")
    public void i_enter_ticket_name_and_ticket_price_for_whitelist() {
        whitelistPage.enterTicketName("Entry ticket");
        whitelistPage.enterTicketPrice("0");
    }

    @And("I click on Ticket configuration in whitelist")
    public void i_click_on_ticket_configuration_in_whitelist() {
        whitelistPage.openTicketConfiguration();
    }

    @Then("I click on Approval List")
    public void i_click_on_approval_list() {
        whitelistPage.expandApprovalList();
    }

    @Then("I enable whitelist")
    public void i_enable_whitelist() {
        whitelistPage.clickApprovalButton();
    }

    @Then("I click on Save in whitelist")
    public void i_click_on_save_in_whitelist() {
        whitelistPage.clickSave();
    }

    @Then("I click on Next again in whitelist")
    public void i_click_on_next_again_in_whitelist() {
        whitelistPage.clickNextAfterSave();
    }

    @And("I click on Next after Next")
    public void i_click_on_next_after_next(){
        whitelistPage.clickNextAfterNext();
    }

    @Then("I click on Publish event in whitelist")
    public void i_click_on_publish_event_in_whitelist() {
        whitelistPage.clickPublishEvent();
    }
    @Then("Event is successfully published")
    public void event_is_successfully_published() {
    }
}
