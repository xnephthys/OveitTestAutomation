package org.skillbrain.page;

import org.openqa.selenium.WebDriver;

public class PageObjectFactory {

    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private WhitelistPage whitelistPage;
    private AvailabilityPage availabilityPage;
    private CancelRegistrationPage cancelRegistrationPage;


    public PageObjectFactory(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage getLoginPage() {
        if (loginPage == null) loginPage = new LoginPage(driver);
        return loginPage;
    }

    public HomePage getHomePage() {
        if (homePage == null) homePage = new HomePage(driver);
        return homePage;
    }

    public WhitelistPage getEventPage() {
        if (whitelistPage == null) whitelistPage = new WhitelistPage(driver);
        return whitelistPage;
    }

    public AvailabilityPage getAvailabilityPage() {
        if (availabilityPage == null) availabilityPage = new AvailabilityPage(driver);
        return availabilityPage;
    }

    public CancelRegistrationPage getCancelRegistrationPage(){
        if (cancelRegistrationPage == null) cancelRegistrationPage = new CancelRegistrationPage(driver);
        return cancelRegistrationPage;
    }
}
