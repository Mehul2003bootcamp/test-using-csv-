package com.CSVFileDataTesting;

import java.io.FileReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.Utilites.Helper;

import au.com.bytecode.opencsv.CSVReader;
import library.Reusability;

public class CSVFileDataTesting {
	
	
	public WebDriver driver;
	String csvfilePath= "D:\\selenium Programmes\\Testing-Using-CSV-File\\CSV Test Data\\Csv Data2.csv";
	
	@BeforeTest
	public void setup() {
		driver=Helper.startBrowser("Chrome");
		driver.navigate().refresh();
		driver.get("http://only-testing-blog.blogspot.com/2014/05/form.html");
		Reusability.capturesscreenshot(driver, "Step 1. Login to Application.");
	}
	@Test
	public void TestingBlog() throws  Exception {
		CSVReader reader =new CSVReader (new FileReader(csvfilePath));
		String[] csvCell;
		while((csvCell =reader.readNext())!=null){
			String Fname =csvCell[0];
			String Lname =csvCell[1];
			String Email =csvCell[2];
			String Mnumb =csvCell[3];
			String CName =csvCell[4];
			driver.findElement(By.name("FirstName")).sendKeys(Fname);
			driver.findElement(By.name("LastName")).sendKeys(Lname);
			driver.findElement(By.name("EmailID")).sendKeys(Email);
			driver.findElement(By.name("MobNo")).sendKeys(Mnumb);
			driver.findElement(By.name("Company")).sendKeys(CName);
			driver.findElement(By.xpath("//input[@value='Submit']")).click();
			driver.switchTo().alert().accept();
			Reusability.capturesscreenshot(driver, "Step2. Refresh only-testing-blog Application");
		}
		reader.close();
		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	
}

}
