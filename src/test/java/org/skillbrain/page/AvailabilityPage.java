package org.skillbrain.page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AvailabilityPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public AvailabilityPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='Create event']/ancestor::button")
    private WebElement createEventButton;

    @FindBy(xpath = "//input[@name=\"name\"]")
    private WebElement eventName;

    @FindBy(name = "start_date")
    private WebElement startDate;

    @FindBy(name = "start_time")
    private WebElement startTime;

    @FindBy(xpath = "//div[contains(@class,'toggler-container')][.//span[normalize-space()='Location']]")
    private WebElement locationSectionToggle;

    @FindBy(xpath = "//input[@name='location']")
    private WebElement locationInput;

    @FindBy(xpath = "//span[normalize-space()='Create ticket']/parent::button")
    private WebElement createTicketButton;

    @FindBy(xpath = "//input[@placeholder='e.g. VIP Area, Entry ticket, etc.']")
    private WebElement ticketNameInput;

    @FindBy(xpath = "//input[@placeholder='Price']")
    private WebElement ticketPriceInput;

    @FindBy(xpath = "//span[normalize-space()='Ticket configuration']/parent::div")
    private WebElement ticketConfigToggle;
    private final By ticketConfigBody = By.xpath("//div[contains(@class,'toggle-ticket-type-form-options')]/following-sibling::div");

    @FindBy(xpath = "//span[normalize-space()='Availability Schedule']/parent::div")
    private WebElement availabilityToggle;
    private By availabilityBody = By.xpath("//span[normalize-space()='Availability Schedule']/parent::div/following-sibling::div");

    @FindBy(name = "sold_from_date")
    private WebElement soldFromDate;

    @FindBy(name = "sold_from_time")
    private WebElement soldFromTime;

    @FindBy(name = "sold_to_date")
    private WebElement soldToDate;

    @FindBy(name = "sold_to_time")
    private WebElement soldToTime;

    @FindBy(xpath = "//span[normalize-space()='Save']/parent::button")
    private WebElement ticketSaveButton;

    @FindBy(xpath = "//span[normalize-space()='Publish event']/parent::button")
    private WebElement publishEventButton;


    private final By nextButton = By.xpath("//button[.//span[normalize-space()='Next'] and not(@disabled)]");

    public void clickNextGeneric() {
        WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(nextButton));
        try {
            btn.click();
        } catch (StaleElementReferenceException e) {
            btn = driver.findElement(nextButton);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
    }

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
        startTime.sendKeys(Keys.ENTER);
        startTime.sendKeys(Keys.TAB);
    }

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

    public void clickCreateTicket() {
        waitForVisibility(createTicketButton, Duration.ofSeconds(10));
        createTicketButton.click();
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

    public void openTicketConfiguration(){
        safeExpand(ticketConfigToggle, ticketConfigBody);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(ticketConfigBody));
    }

    public void openAvailabilitySchedule() {
        safeExpand(availabilityToggle, availabilityBody);
    }

    public void setTicketAvailability(String fromDate, String fromTime, String toDate, String toTime) {
        openTicketConfiguration();
        openAvailabilitySchedule();

        waitForVisibility(soldFromDate, Duration.ofSeconds(10));
        soldFromDate.clear();
        soldFromDate.sendKeys(fromDate);
        soldFromDate.sendKeys(Keys.TAB);

        waitForVisibility(soldFromTime, Duration.ofSeconds(10));
        soldFromTime.clear();
        soldFromTime.sendKeys(fromTime);
        soldFromTime.sendKeys(Keys.ENTER);

        waitForVisibility(soldToDate, Duration.ofSeconds(10));
        soldToDate.clear();
        soldToDate.sendKeys(toDate);
        soldToDate.sendKeys(Keys.TAB);

        waitForVisibility(soldToTime, Duration.ofSeconds(10));
        soldToTime.clear();
        soldToTime.sendKeys(toTime);
        soldToTime.sendKeys(Keys.ENTER);
    }

    public void clickTicketSave() {
        waitForVisibility(ticketSaveButton, Duration.ofSeconds(10));
        ticketSaveButton.click();
    }

    public void clickPublishEvent() {
        waitForVisibility(publishEventButton, Duration.ofSeconds(10));
        publishEventButton.click();
    }

    public void clickNext(){
        clickNextGeneric();
    }

    public void clickNextAfterSave(){
        clickNextGeneric();
    }

    public void clickNextAgain(){
        clickNextGeneric();
    }
}

