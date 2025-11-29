package stepdefinition;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.DestinationOfTheWeek;
import pageobjects.HomePage;

public class TC4_destinationoftheweek {
	HomePage homePage = new HomePage(hooks.driver);
	DestinationOfTheWeek dotw = new DestinationOfTheWeek(hooks.driver);
	
	@Given("user is in the home page")
	public void user_is_in_the_home_page() throws InterruptedException {
		try {
		    Boolean homeLink = homePage.verifyLinkInHomePage();
		    Assert.assertTrue(homeLink, "User should be in the Home page");
		} catch (NoSuchElementException e) {
		    Assert.fail("Error loading Home page");
		}
	}
	
	@When("user clicks on the destination of the week link")
	public void user_clicks_on_the_destination_of_the_week_link() {
	    homePage.viewDestinationOfTheWeek();
	}
	
	@Then("user is taken to details of destination of the week")
	public void user_is_taken_to_details_of_destination_of_the_week() {
		try {
		    Boolean dotwLink = dotw.verifyDestinationOfTheWeek();
		    Assert.assertTrue(dotwLink, "User should be able to view destination of the week");
		} catch (NoSuchElementException e) {
		    Assert.fail("Error loading destination of the week");
		}
	}

	
}
