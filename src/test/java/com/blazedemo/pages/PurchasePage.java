package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.support.PageFactory;

public class PurchasePage {

    private WebDriver driver;

    @FindBy(id = "inputName")
    private WebElement nameField;

    @FindBy(id = "address")
    private WebElement addressField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "state")
    private WebElement stateField;

    @FindBy(id = "zipCode")
    private WebElement zipCodeField;

    @FindBy(id = "creditCardNumber")
    private WebElement creditCardField;

    @FindBy(id = "creditCardMonth")
    private WebElement creditCardMonthField;

    @FindBy(id = "creditCardYear")
    private WebElement creditCardYearField;

    @FindBy(id = "nameOnCard")
    private WebElement nameOnCardField;

    @FindBy(css = "input.btn.btn-primary")
    private WebElement purchaseFlightButton;

    @FindBy(css = "h2")
    private WebElement pageHeading;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterPassengerDetails(String name, String address,
                                       String city, String state, String zip) {
        nameField.clear();    nameField.sendKeys(name);
        addressField.clear(); addressField.sendKeys(address);
        cityField.clear();    cityField.sendKeys(city);
        stateField.clear();   stateField.sendKeys(state);
        zipCodeField.clear(); zipCodeField.sendKeys(zip);
    }

    public void enterPaymentDetails(String cardNumber, String month,
                                     String year, String nameOnCard) {
        creditCardField.clear();      creditCardField.sendKeys(cardNumber);
        creditCardMonthField.clear(); creditCardMonthField.sendKeys(month);
        creditCardYearField.clear();  creditCardYearField.sendKeys(year);
        nameOnCardField.clear();      nameOnCardField.sendKeys(nameOnCard);
    }

    public ConfirmationPage clickPurchaseFlight() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(purchaseFlightButton));

        purchaseFlightButton.click();

        return new ConfirmationPage(driver);
    }

    public boolean isPageLoaded() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(pageHeading));

        return pageHeading.isDisplayed();
    }
}
