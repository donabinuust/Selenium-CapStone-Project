package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class screenshots {
	private static int counter = 0;
	public static String takeScreenshot(WebDriver driver) throws IOException {
		  counter++;
		  File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	      String destPath = "C:\\Users\\Administrator\\Desktop\\selenium_demo\\seleniumcapstone\\screenshots\\img" + counter + ".jpeg";
		  File destFile = new File(destPath);
	      Files.copy(srcFile, destFile);
		  return destPath;
	}

}
