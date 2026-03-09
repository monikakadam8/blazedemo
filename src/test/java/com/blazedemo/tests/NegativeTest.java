package com.blazedemo.tests;

import com.blazedemo.pages.*;
//import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeTest extends BaseTest {
	//Negative Test Cases (TC05, TC06, TC07)
    // TC05 — Blank credit card 
	@Test(groups = "negative", description = "TC05: Blank credit card")
	public void testBlankCreditCard() {

	    HomePage homePage = new HomePage(driver);
	    homePage.selectDepartureCity("Boston");
	    homePage.selectDestinationCity("New York");

	    PurchasePage purchasePage =
	            homePage.clickFindFlights().chooseFirstFlight();

	    purchasePage.enterPassengerDetails(
	            "Test User", "123 St", "Boston", "MA", "02101");

	    purchasePage.enterPaymentDetails("", "12", "2025", "Test User");

	    ConfirmationPage confirmPage =
	            purchasePage.clickPurchaseFlight();

	    boolean bookingConfirmed = confirmPage.isBookingConfirmed();

	    Assert.assertFalse(
	            bookingConfirmed,
	            "Booking should NOT be confirmed with blank credit card");
	}
    // TC06 — Non-numeric credit card characters
	@Test(groups = "negative", description = "TC06: Invalid credit card")
	public void testInvalidCreditCardCharacters() {

	    HomePage homePage = new HomePage(driver);
	    homePage.selectDepartureCity("Boston");
	    homePage.selectDestinationCity("New York");

	    PurchasePage purchasePage =
	            homePage.clickFindFlights().chooseFirstFlight();

	    purchasePage.enterPassengerDetails(
	            "Test User", "123 St", "Boston", "MA", "02101");

	    purchasePage.enterPaymentDetails(
	            "ABCD-EFGH-IJKL", "12", "2025", "Test User");

	    ConfirmationPage confirmPage =
	            purchasePage.clickPurchaseFlight();

	    boolean bookingConfirmed = confirmPage.isBookingConfirmed();

	    Assert.assertFalse(
	            bookingConfirmed,
	            "Booking should NOT succeed with invalid card characters");
	}

    // TC07 — Same departure and destination city
	@Test(groups = "negative", description = "TC07: Same departure and destination")
	public void testSameDepartureAndDestination() {

	    HomePage homePage = new HomePage(driver);
	    homePage.selectDepartureCity("Boston");
	    homePage.selectDestinationCity("Boston");

	    ReservePage reservePage = homePage.clickFindFlights();

	    int flights = reservePage.getFlightCount();

	    Assert.assertEquals(
	            flights,
	            0,
	            "Flights should not appear for same departure and destination");
	}
}

