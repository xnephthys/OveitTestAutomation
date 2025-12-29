package org.skillbrain.page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CancelRegistrationPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CancelRegistrationPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[contains(@class,'card-action-button')][.//p[normalize-space()='More']]")
    private WebElement moreButton;

    @FindBy(xpath = "//a[normalize-space()='Orders' and contains(@href,'/seller/orders?')]")
    private WebElement ordersButton;

    @FindBy(xpath = "//button[contains(@class,'ripple-button') and .//span[normalize-space()='Deny']]")
    private WebElement denyButton;

    public void clickMore() {
        WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//p[normalize-space()='More']")));
        btn.click();
    }

    public void openOrders() {
        try {
            if (!ordersButton.isDisplayed()) clickMore();
        } catch (Exception ignore) { clickMore(); }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(ordersButton)).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/seller/orders"));
    }

    public void openOrderById(String orderId) {
        By orderLink = By.xpath("//a[normalize-space()='" + orderId + "']");
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(orderLink));
        link.click();
        wait.until(ExpectedConditions.urlContains("/seller/orders/view"));
    }

    public void clickDeny() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", denyButton);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(denyButton)).click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", denyButton);
        }
    }

    public void assertDenied() {
        By successText = By.xpath("//*[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'denied') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cancelled')]");
        wait.until(ExpectedConditions.presenceOfElementLocated(successText));
    }

    public void confirmDenyAlert() {
        try {
            Alert alert = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (TimeoutException e) {
            System.out.println("No alert appeared.");
        }
    }
}


