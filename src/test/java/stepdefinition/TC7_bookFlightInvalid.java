package stepdefinition;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageobjects.Booking;

public class TC7_bookFlightInvalid {
	Booking b = new Booking(hooks.driver);
	
	@Then("system displays booking error message")
	public void system_displays_booking_error_message() throws InterruptedException {
		try {
			Thread.sleep(3000);
		    Boolean booked = b.verifyBooking();
		    Assert.assertFalse(booked, "Booking must not be allowed");
		} catch (NoSuchElementException e) {
		    Assert.fail("Error: booking confirmation using invalid credentials");
		}
	}
	
}
