package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    private WebDriver driver;

    @FindBy(name = "fromPort")
    private WebElement departureDropdown;

    @FindBy(name = "toPort")
    private WebElement destinationDropdown;

    @FindBy(css = "input.btn.btn-primary")
    private WebElement findFlightsButton;

    @FindBy(xpath = "//h1[contains(text(),'Welcome to the Simple Travel Agency')]")
    private WebElement pageHeading;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectDepartureCity(String city) {
        new Select(departureDropdown).selectByVisibleText(city);
    }

    public void selectDestinationCity(String city) {
        new Select(destinationDropdown).selectByVisibleText(city);
    }

    public ReservePage clickFindFlights() {
        findFlightsButton.click();
        return new ReservePage(driver);
    }

    public boolean isPageLoaded() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(departureDropdown));
        wait.until(ExpectedConditions.visibilityOf(destinationDropdown));

        return departureDropdown.isDisplayed()
                && destinationDropdown.isDisplayed();
    }
    public String getPageTitle() {
        return driver.getTitle();
    }
}
