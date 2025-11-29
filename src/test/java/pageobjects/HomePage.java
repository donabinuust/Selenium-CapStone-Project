package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;
    private By welcomeText = By.xpath("//h1[contains(text(),'Welcome to the Simple Travel Agency!')]");
    private By destinationOfTheWeek = By.linkText("destination of the week! The Beach!");
    
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean verifyLinkInHomePage() throws InterruptedException {
    	try {
    		return driver.findElement(welcomeText).isDisplayed();
		} catch (Exception e) {
			return false;
		}
        
    }
    
    public void viewDestinationOfTheWeek() {
    	driver.findElement(destinationOfTheWeek).click();
    }
    
}