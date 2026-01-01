package library;

import java.io.File;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class Reusability {
	public static void capturesscreenshot(WebDriver driver,String ScreenshotName) {
		try {
			TakesScreenshot ts =(TakesScreenshot) driver;
			File  source =ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source, new File("./ScreenShots/"+ScreenshotName+".png"));
			System.out.println("Captured Screenshot-By selenium");
		} catch (Exception e) {
			System.out.println("Exception while taking the Screenshot" + e.getMessage());
			e.printStackTrace();
		
	}
	}}


