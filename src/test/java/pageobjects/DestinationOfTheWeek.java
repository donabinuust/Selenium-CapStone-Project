package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DestinationOfTheWeek {
    WebDriver driver;
    private By destinationOfTheWeek = By.xpath("//div[contains(text(), 'Destination of the week')]");
    
    public DestinationOfTheWeek(WebDriver driver) {
        this.driver = driver;
    }
    
    public boolean verifyDestinationOfTheWeek() {
    	try {
    		System.out.println();
    		return driver.findElement(destinationOfTheWeek).isDisplayed();
		} catch (Exception e) {
			return false;
		}
    }
    
}