package com.blazedemo.tests;

import com.blazedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenTest extends BaseTest {
	//Multiple Bookings with @DataProvider (TC04)
    // TC04 — Multiple bookings with different data sets
    @DataProvider(name = "bookingData")
    public Object[][] getBookingData() {
        return new Object[][] {
            // { departure, destination, name,  address,       city,       state, zip,    card,             month, year, nameOnCard }
            { "Boston",  "New York",  "Alice Smith",  "10 Oak Ave",   "Boston",   "MA", "02101", "4111111111111111", "11", "2025", "Alice Smith" },
            { "Paris",   "London",   "Bob Johnson",  "22 Elm St",    "Paris",    "IL", "61944", "5500005555555559", "06", "2026", "Bob Johnson" },
            { "Portland","Berlin",   "Carol White",  "5 Pine Blvd",  "Portland", "OR", "97201", "340000000000009",  "03", "2027", "Carol White" },
        };
    }

    @Test(dataProvider = "bookingData", groups = "datadriven",
         description = "TC04: Data-driven booking test")
    public void testMultipleBookings(String departure, String destination,
                                      String name,      String address,
                                      String city,      String state,
                                      String zip,       String card,
                                      String month,     String year,
                                      String nameOnCard) {
        System.out.println("Testing booking: " + departure + " -> " + destination
                           + " for " + name);

        HomePage homePage = new HomePage(driver);
        homePage.selectDepartureCity(departure);
        homePage.selectDestinationCity(destination);

        ReservePage reservePage = homePage.clickFindFlights();
        Assert.assertTrue(reservePage.isFlightTableDisplayed(),
            "Flight table must be visible for route: " + departure + " -> " + destination);

        PurchasePage purchasePage = reservePage.chooseFirstFlight();
        purchasePage.enterPassengerDetails(name, address, city, state, zip);
        purchasePage.enterPaymentDetails(card, month, year, nameOnCard);

        ConfirmationPage confirmPage = purchasePage.clickPurchaseFlight();
        Assert.assertTrue(confirmPage.isBookingConfirmed(),
            "Booking should be confirmed for: " + name);

        System.out.println("Booking CONFIRMED for: " + name);
    }
}
