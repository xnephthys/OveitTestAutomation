package org.skillbrain.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.skillbrain.page.CancelRegistrationPage;
import org.skillbrain.page.LoginPage;
import org.skillbrain.utilities.TestContextSetup;


public class CancelRegistrationStepDefinition {

    private TestContextSetup context;
    private LoginPage loginPage;
    private CancelRegistrationPage cancelRegistrationPage;

    public CancelRegistrationStepDefinition(TestContextSetup testContextSetup) {
        this.context = testContextSetup;
        this.loginPage = context.pageObjectFactory.getLoginPage();
        this.cancelRegistrationPage = context.pageObjectFactory.getCancelRegistrationPage();
    }

    @Given("Login on Oveit")
    public void login_on_oveit() {
        loginPage.navigateToLogin();
        loginPage.login();
    }

    @When("I open More menu")
    public void i_open_more_menu(){
        cancelRegistrationPage.clickMore();
    }

    @And("I open Orders from More menu")
    public void i_open_orders_from_more_menu() {
        cancelRegistrationPage.openOrders();
    }

    @And("I open order with id {string}")
    public void i_open_order_with_id(String orderId) {
        cancelRegistrationPage.openOrderById(orderId);
    }

    @And("I click Deny on the order")
    public void i_click_deny_on_the_order() {
        cancelRegistrationPage.clickDeny();
        cancelRegistrationPage.confirmDenyAlert();
    }

    @Then("The order is denied successfully")
    public void the_order_is_denied_successfully() {
        cancelRegistrationPage.assertDenied();
    }
}

