package com.blazedemo.tests;

import com.blazedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest {
	//Smoke + Functional (TC01, TC02, TC03)
    // TC01 — Verify homepage loads 
    @Test(groups = "smoke", description = "TC01: Verify homepage loads")
    public void testHomePageLoads() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isPageLoaded(),
            "Homepage should load with dropdowns visible");
        Assert.assertEquals(homePage.getPageTitle(),
            "BlazeDemo", "Page title should be BlazeDemo");
        System.out.println("TC01 PASSED: Homepage loaded successfully");
    }

    // TC02 — Search flights with valid cities
    @Test(groups = "functional", description = "TC02: Search flights")
    public void testSearchFlightsWithValidCities() {
        HomePage homePage = new HomePage(driver);
        homePage.selectDepartureCity("Boston");
        homePage.selectDestinationCity("New York");
        ReservePage reservePage = homePage.clickFindFlights();

        Assert.assertTrue(reservePage.isFlightTableDisplayed(),
            "Flight results table should be displayed");
        Assert.assertTrue(reservePage.getFlightCount() > 0,
            "At least one flight should be available");
        System.out.println("TC02 PASSED: Found " + reservePage.getFlightCount() + " flights");
    }

    // TC03 — Complete a full flight booking
    @Test(groups = "functional", description = "TC03: Complete booking")
    public void testCompleteFlightBooking() {
        HomePage homePage = new HomePage(driver);
        homePage.selectDepartureCity("Boston");
        homePage.selectDestinationCity("New York");

        ReservePage reservePage = homePage.clickFindFlights();
        PurchasePage purchasePage = reservePage.chooseFirstFlight();

        Assert.assertTrue(purchasePage.isPageLoaded(),
            "Purchase page should load after selecting a flight");

        purchasePage.enterPassengerDetails(
            "John Doe", "123 Main St", "Boston", "MA", "02101");
        purchasePage.enterPaymentDetails(
            "4111111111111111", "12", "2025", "John Doe");

        ConfirmationPage confirmPage = purchasePage.clickPurchaseFlight();

        Assert.assertTrue(confirmPage.isBookingConfirmed(),
            "Booking confirmation message should be displayed");
        Assert.assertTrue(confirmPage.isBookingTableDisplayed(),
            "Booking details table should be shown");

        System.out.println("TC03 PASSED: Booking confirmed!");
        System.out.println("Confirmation: " + confirmPage.getConfirmationHeading());
    }
}

