package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class Booking {
	WebDriver driver;
    private By source = By.name("fromPort");
    private By dest = By.name("toPort");
    private By findFlightsButton = By.xpath("//input[@value='Find Flights']");
    private By listOfFlights = By.xpath("//h3[contains(text(),'Flights from')]");
    private By chooseFlightButton = By.xpath("(//input[@value='Choose This Flight'])[1]");
    private By name = By.id("inputName");
    private By address = By.id("address");
    private By city = By.id("city");
    private By state = By.id("state");
    private By zipCode = By.id("zipCode");
    private By cardType = By.name("cardType");
    private By creditCard = By.id("creditCardNumber");
    private By month = By.id("creditCardMonth");
    private By year = By.id("creditCardYear");
    private By nameOnCard = By.id("nameOnCard");
    private By purchaseButton = By.xpath("//input[@value='Purchase Flight']");
    private By reservationConfirmation = By.xpath("//h2[contains(text(),'has been reserved.')]");
    private By bookingConfirmation = By.xpath("//h1[contains(text(),'Thank you for your purchase today!')]");
    
    public Booking(WebDriver driver) {
        this.driver = driver;
    }
    
    public void selectSource(String fromCity) {
    	new Select(driver.findElement(source)).selectByVisibleText(fromCity);
    }
    
    public void selectDestination(String toCity) {
    	new Select(driver.findElement(dest)).selectByVisibleText(toCity);
    }
    
    public void clickFindFlightsButton() {
    	driver.findElement(findFlightsButton).click();
    }
    
    public boolean verifyFlightsPage() {
    	try {
    		return driver.findElement(listOfFlights).isDisplayed();
		} catch (Exception e) {
			return false;
		}
    }
    
    public boolean verifyReservation() {
    	try {
    		return driver.findElement(reservationConfirmation).isDisplayed();
		} catch (Exception e) {
			return false;
		}
    }
    
    public boolean verifyBooking() {
    	try {
    		return driver.findElement(bookingConfirmation).isDisplayed();
		} catch (Exception e) {
			return false;
		}
    }
    
    public void clickChooseFlightButton() {
    	driver.findElement(chooseFlightButton).click();
    }
    
    public void enterName(String n) {
    	driver.findElement(name).sendKeys(n);
    }
    
    public void enterAddress(String a) {
    	driver.findElement(address).sendKeys(a);
    }
    
    public void enterCity(String c) {
    	driver.findElement(city).sendKeys(c);
    }
    
    public void enterState(String s) {
    	driver.findElement(state).sendKeys(s);
    }
    
    public void enterZipCode(String z) {
    	driver.findElement(zipCode).sendKeys(z);
    }
    
    public void selectCardType(String ct) {
    	new Select(driver.findElement(cardType)).selectByVisibleText(ct);
    }
    
    public void enterCreditCard(String n) {
    	driver.findElement(creditCard).sendKeys(n);
    }
    
    public void enterCreditCardMonth(String m) {
    	driver.findElement(month).sendKeys(m);
    }
    
    public void enterCreditCardYear(String y) {
    	driver.findElement(year).sendKeys(y);
    }
    
    public void enterNameOnCard(String n) {
    	driver.findElement(nameOnCard).sendKeys(n);
    }
    
    public void clickPurchaseButton() {
    	driver.findElement(purchaseButton).click();
    }
}

