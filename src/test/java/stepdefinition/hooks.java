package stepdefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

import com.relevantcodes.extentreports.LogStatus;
import utilities.reportGenerator;
import utilities.screenshots;

public class hooks {
	public static WebDriver driver;
	
	@Before
	public void before_every_scenario(Scenario scenario) throws InterruptedException {
		driver = new EdgeDriver();
		reportGenerator.test = reportGenerator.extent.startTest(scenario.getName());
		driver.get("https://blazedemo.com/");
	}
	
	@After
	public void after_every_scenario(Scenario scenario) throws IOException, InterruptedException {
		if (scenario.isFailed()) {
			String screenshotPath = screenshots.takeScreenshot(driver);
			reportGenerator.test.log(LogStatus.FAIL, "Scenario failed: " + scenario.getName());
            reportGenerator.test.log(LogStatus.FAIL, reportGenerator.test.addScreenCapture(screenshotPath));
            Allure.step("Scenario failed: " + scenario.getName());
        } else {
            reportGenerator.test.log(LogStatus.PASS, "Scenario passed: " + scenario.getName());
            Allure.step("Scenario passed: " + scenario.getName());
        }
		
        reportGenerator.extent.endTest(reportGenerator.test);

		driver.quit();
	}

}
