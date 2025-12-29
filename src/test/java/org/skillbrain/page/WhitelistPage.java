package org.skillbrain.page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class WhitelistPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public WhitelistPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[.//span[normalize-space()='Create event']]")
    private WebElement createEventButton;

    @FindBy(xpath = "//label[normalize-space()='Event name']/following::input[@name='name'][1]")
    private WebElement eventName;

    @FindBy(name = "start_date")
    private WebElement startDate;

    @FindBy(name = "start_time")
    private WebElement startTime;

//    @FindBy(name = "end_date")
//    private WebElement endDate;

//    @FindBy(name = "end_time")
//    private WebElement endTime;

    @FindBy(xpath = "//div[contains(@class,'toggler-container') and contains(@class,'toggle-options')][.//span[normalize-space()='Location']]")
    private WebElement locationSectionToggle;

    @FindBy(xpath = "//div[contains(@class,'toggler-container') and .//span[normalize-space()='Location']]/following-sibling::div[1]//input[contains(@class,'standard-input')]")
    private WebElement locationInput;

    @FindBy(xpath = "//button[.//span[normalize-space()='Next'] and not(@disabled)]")
    private WebElement nextButton;

    @FindBy(xpath = "//span[normalize-space()='Create ticket']")
    private WebElement createTicketButton;

    @FindBy(xpath = "//input[@placeholder='e.g. VIP Area, Entry ticket, etc.']")
    private WebElement ticketNameInput;

    @FindBy(xpath = "//input[@placeholder='Price']")
    private WebElement ticketPriceInput;

    @FindBy(xpath = "//span[normalize-space()='Ticket configuration']/parent::div")
    private WebElement clickOnTicketConfig;

    @FindBy(xpath = "//div[contains(@class,'toggler-container')][.//span[contains(normalize-space(),'Approval')]]")
    private WebElement approvalList;

    @FindBy(css = "input[name='is_whitelisted']")
    private WebElement enableButton;

    @FindBy(css = "input[name='is_whitelisted']")
    private WebElement whitelistCheckboxInApproval;

    @FindBy(xpath = "//span[normalize-space()='Save']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[.//span[normalize-space()='Publish event']]")
    private WebElement publishEventButton;

    private static final By NEXT_BTN = By.xpath("//button[.//span[normalize-space()='Next'] and not(@disabled)]");
    private static final By RIPPLE = By.cssSelector(".ripple");
    private final By[] eventNameLocators = new By[]{
            By.cssSelector("input[name='name']:not([type='hidden'])"),
            By.xpath("//label[normalize-space()='Event name']/following::input[1]"),
            By.xpath("//input[@placeholder='Event name' or @name='title' or @id='event-name']")
    };

    public void clickCreateEvent() {
        safeClick(createEventButton);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='name']")));
    }

    public void enterEventName(String name) {
        waitForVisibility(eventName, Duration.ofSeconds(10));
        eventName.clear();
        eventName.sendKeys(name);
    }

    public void enterStartDate(String date) {
        wait.until(ExpectedConditions.visibilityOf(startDate)).sendKeys(date);
    }

    public void enterStartTime(String time) {
        wait.until(ExpectedConditions.visibilityOf(startTime)).sendKeys(time);
    }

//    public void enterEndDate(String date) {
    //       wait.until(ExpectedConditions.visibilityOf(endDate)).sendKeys(date);
    //   }

//    public void enterEndTime(String time) {
    //       wait.until(ExpectedConditions.visibilityOf(endTime)).sendKeys(time);
    //  }

    public void expandLocationSection() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", locationSectionToggle);
        wait.until(ExpectedConditions.elementToBeClickable(locationSectionToggle));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", locationSectionToggle);

        wait.until(ExpectedConditions.visibilityOf(locationInput));
    }

    public void setLocation(String value) {
        waitForVisibility(locationInput, Duration.ofSeconds(10));
        locationInput.clear();
        locationInput.sendKeys(value);
    }

    public void clickNext() {
        By ripple = By.cssSelector(".ripple");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.invisibilityOfElementLocated(ripple));
        } catch (Exception ignore) {
        }
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", nextButton);
        wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        try {
            nextButton.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextButton);
        }
    }

    public void clickCreateTicket() {
        wait.until(ExpectedConditions.visibilityOf(createTicketButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createTicketButton);
    }

    public void enterTicketName(String ticketName) {
        waitForVisibility(ticketNameInput, Duration.ofSeconds(10));
        ticketNameInput.clear();
        ticketNameInput.sendKeys(ticketName);
    }

    public void enterTicketPrice(String price) {
        waitForVisibility(ticketPriceInput, Duration.ofSeconds(10));
        ticketPriceInput.clear();
        ticketPriceInput.sendKeys(price);
    }

    public void openTicketConfiguration() {
        scrollToElement(clickOnTicketConfig);
        getDriverWait().until(ExpectedConditions.elementToBeClickable(clickOnTicketConfig)).click();
        getDriverWait().until(ExpectedConditions.visibilityOf(approvalList));
    }

    public void expandApprovalList() {
        openTicketConfiguration();
        getDriverWait().until(ExpectedConditions.elementToBeClickable(approvalList)).click();
        getDriverWait().until(ExpectedConditions.visibilityOf(enableButton));
    }

    public void clickApprovalButton() {
        getDriverWait().until(ExpectedConditions.elementToBeClickable(enableButton)).click();
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public void clickNextAfterSave() {
        clickNextRobust();
    }

    public void clickNextAfterNext() {
        clickNextRobust();
    }

    private void clickNextRobust() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.invisibilityOfElementLocated(RIPPLE));
        } catch (Exception ignore) {
        }

        WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(NEXT_BTN));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(btn));

        try {
            btn.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.invisibilityOfElementLocated(RIPPLE));
        } catch (Exception ignore) {
        }
    }

    public void clickPublishEvent() {
        By ripple = By.cssSelector(".ripple");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.invisibilityOfElementLocated(ripple));
        } catch (Exception ignore) {
        }
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", publishEventButton);
        wait.until(ExpectedConditions.elementToBeClickable(publishEventButton));

        try {
            publishEventButton.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", publishEventButton);
        }
    }
}
