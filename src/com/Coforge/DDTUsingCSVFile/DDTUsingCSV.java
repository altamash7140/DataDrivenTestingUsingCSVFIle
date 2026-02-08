package com.Coforge.DDTUsingCSVFile;

import java.io.FileReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import au.com.bytecode.opencsv.CSVReader;
import library.Reusability;
import utility.Helper;

public class DDTUsingCSV {

	// Make a variable to store CSV file's path
	String CsvPath = "C:\\CSVTestData\\SauceLabCsvData";
	WebDriver driver;

	@BeforeTest
	public void setup() throws Exception {
		WebDriver driver = Helper.startBrowser("GC");
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html");
		Reusability.capturedScreenShot(driver, "1. Login to only-testing-blog Application");
	}

	@Test
	public void locatorsTestingBlog() throws Exception {
		CSVReader Reader = new CSVReader(new FileReader(CsvPath));
		String[] CsvCell;
		while((CsvCell = Reader.readNext()) != null) {
		String Fname = CsvCell[0];
		String Lname = CsvCell[1];
		String Email = CsvCell[2];
		String Number = CsvCell[3];
		String CName = CsvCell[4];
		
		driver.findElement(By.name("FirstName")).sendKeys(Fname);
		driver.findElement(By.name("LastName")).sendKeys(Lname);
		driver.findElement(By.name("EmailID")).sendKeys(Email);
		driver.findElement(By.name("MobNo")).sendKeys(Number);
		driver.findElement(By.name("Company")).sendKeys(CName);
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		driver.switchTo().alert().accept();
			Reusability.capturedScreenShot(driver, "2. refresh onlt-testing-blog Application");
		}
		Reader.close();
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
