package stepdefinition;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.Booking;

public class TC6_bookFlightValid {
	Booking b = new Booking(hooks.driver);
	
	@When("user chooses a flight")
	public void user_chooses_a_flight() throws InterruptedException {
		Thread.sleep(3000);
	    b.clickChooseFlightButton();
	    Thread.sleep(3000);
	    try {
		    Boolean reserved = b.verifyReservation();
		    Assert.assertTrue(reserved, "Reservation must be confirmed");
		} catch (NoSuchElementException e) {
		    Assert.fail("Error confirming reservation");
		}
	}
	
	@When("user enters his {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string}")
	public void user_enters_details(String name, String address, String city, String state, String zipcode, String cardtype, String cardno, String month, String year, String nameoncard) {
		b.enterName(name);
		b.enterAddress(address);
		b.enterCity(city);
		b.enterState(state);
		b.selectCardType(cardtype);
		b.enterCreditCard(cardno);
		b.enterCreditCardMonth(month);
		b.enterCreditCardYear(year);
		b.enterNameOnCard(nameoncard);
		b.clickPurchaseButton();
	}
	
	@Then("booking is confirmed")
	public void booking_is_confirmed() throws InterruptedException {
		try {
			Thread.sleep(3000);
		    Boolean booked = b.verifyBooking();
		    Assert.assertTrue(booked, "Booking must be confirmed");
		} catch (NoSuchElementException e) {
		    Assert.fail("Error confirming booking");
		}
	}
	
}
