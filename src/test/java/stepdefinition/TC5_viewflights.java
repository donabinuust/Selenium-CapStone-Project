package stepdefinition;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.Booking;

public class TC5_viewflights {
	Booking b = new Booking(hooks.driver);
	
	@When("user selects {string} and {string}")
	public void user_selects(String s, String d) {
	    b.selectSource(s);
	    b.selectDestination(d);
	    b.clickFindFlightsButton();
	}
	
	@Then("list of available flights is displayed")
	public void list_of_available_flights_is_displayed() throws InterruptedException {
		try {
			Thread.sleep(3000);
		    Boolean listOfFlightsPage = b.verifyFlightsPage();
		    Assert.assertTrue(listOfFlightsPage, "List of available flights should be displayed");
		} catch (NoSuchElementException e) {
		    Assert.fail("Error loading list of available flights");
		}
	}

}
