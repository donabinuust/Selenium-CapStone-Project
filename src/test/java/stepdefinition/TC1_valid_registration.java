package stepdefinition;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.HomePage;
import pageobjects.RegisterPage;

public class TC1_valid_registration {
	
	RegisterPage registerPage = new RegisterPage(hooks.driver);
	
	@Given("user is in the register page")
	public void user_is_in_the_register_page() {
	    registerPage.openRegisterPage();
	}
	
	@When("user enters {string} and {string} and {string} and {string}")
	public void user_enters_and(String name, String company, String email, String password) {
	    registerPage.enterName(name);
	    registerPage.enterCompany(company);
	    registerPage.enterEmail(email);
	    registerPage.enterPassword(password);
	    registerPage.enterConfirmPassword(password);
	    registerPage.clickRegister();
	}
	
	@Then("user is taken to home page")
	public void user_is_taken_to_home_page() throws InterruptedException {
		try {
			HomePage homePage = new HomePage(hooks.driver);
		    Boolean homeLink = homePage.verifyLinkInHomePage();
		    Assert.assertTrue(homeLink, "User should be taken to Home page");
		} catch (NoSuchElementException e) {
		    Assert.fail("419 Page Expired, registration failed");
		}
	}
	
}
