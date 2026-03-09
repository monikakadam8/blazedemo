package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class ReservePage {

    private WebDriver driver;

    @FindBy(css = "table.table tr td input[type='submit']")
    private List<WebElement> chooseFlightButtons;

    @FindBy(css = "h3")
    private WebElement pageHeading;

    @FindBy(css = "table.table")
    private WebElement flightTable;

    public ReservePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Choose first available flight
    public PurchasePage chooseFirstFlight() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfAllElements(chooseFlightButtons));

        chooseFlightButtons.get(0).click();

        return new PurchasePage(driver);
    }

    // Choose flight by index (0-based)
    public PurchasePage chooseFlightByIndex(int index) {
        chooseFlightButtons.get(index).click();
        return new PurchasePage(driver);
    }

    public boolean isFlightTableDisplayed() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(flightTable));

        return flightTable.isDisplayed();
    }
    public int getFlightCount() {
        return chooseFlightButtons.size();
    }

    public String getPageHeading() {
        return pageHeading.getText();
    }
}
