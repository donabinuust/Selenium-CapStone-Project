package stepdefinition;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageobjects.HomePage;

public class TC2_invalid_registration {
	
	@Then("user sees an error message")
	public void user_sees_an_error() throws InterruptedException {
		try {
			HomePage homePage = new HomePage(hooks.driver);
		    Boolean homeLink = homePage.verifyLinkInHomePage();
		    Assert.assertFalse(homeLink, "User should not be taken to Home page");
		} catch (Exception e) {
		    Assert.fail("Error: User navigated to home page with invalid credentials");
		}
	}
	
}
