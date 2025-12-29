package org.skillbrain.page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    public WebDriver driver;
    public WebDriverWait driverWait;


    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.driverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void waitForVisibility(WebElement element, Duration duration) {
        WebDriverWait wait = new WebDriverWait(driver, duration);
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForText(String text, Duration duration) {
        By xpath = By.xpath(String.format("//*[contains(text(), '%s')]", text));
        driverWait = new WebDriverWait(driver, duration);
        driverWait.until(ExpectedConditions.presenceOfElementLocated(xpath));
    }

    public void waitForClick(WebElement element, Duration duration) {
        WebDriverWait wait = new WebDriverWait(driver, duration);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void setWait() {
        if (driverWait == null) {
            driverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        }
    }

    public void safeClick(WebElement element) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(element))
                    .click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public void safeExpand(WebElement toggle, By bodyLocator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", toggle);
        if (driver.findElements(bodyLocator).stream().noneMatch(WebElement::isDisplayed)) {
            getDriverWait().until(ExpectedConditions.elementToBeClickable(toggle)).click();
        }
        getDriverWait().until(ExpectedConditions.visibilityOfElementLocated(bodyLocator));
    }

    public WebDriverWait getDriverWait(){
        return driverWait;
    }

}
