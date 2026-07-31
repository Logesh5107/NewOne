package com.OrangeHrm.GenericUtilities;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.FileNotFoundException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.OrangeHrm.POM.AddEmployee;
import com.OrangeHrm.POM.AdminPage;
import com.OrangeHrm.POM.EditEmp;
import com.OrangeHrm.POM.Homepage;
import com.OrangeHrm.POM.Login_Page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.beust.jcommander.Parameter;

public class Base_Test {

	public WebDriver driver;

	public static WebDriver sdriver;

	public ExtentSparkReporter spark;

	public ExtentReports report;

	public ExtentTest test;

	public File_utlity futil;

	public Login_Page login;

	public Homepage home;

	public AddEmployee addemp;

	public AdminPage admin;

	public EditEmp edit;

	public WebDriver_utility webutil;

	@BeforeSuite
	public void Bs() {

		Reporter.log("Database Connected", true);
	}

	@BeforeTest
	public void Bt() {

		Reporter.log("Reports starts", true);

		spark = new ExtentSparkReporter(FrameWork_Constants.reports);

		report = new ExtentReports();

		report.attachReporter(spark);

		test = report.createTest("Module");
	}

	@Parameters("browser")
	@BeforeClass
	public void Bc(String browser) throws FileNotFoundException {

		futil = new File_utlity();

//		String browser = futil.readDataFromProperties("browsername");

		String url = futil.readDataFromProperties("baseurl");

		if (browser.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} else {

			throw new RuntimeException("Invalid browser");
		}

		sdriver = driver;

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(url);

	}

	@BeforeMethod
	public void Bm() throws FileNotFoundException {

		login = new Login_Page(driver);

		login.getUser().sendKeys(futil.readDataFromProperties("username"));

		login.getPass().sendKeys(futil.readDataFromProperties("password"));

		login.getLogin().click();

	}

	@AfterMethod
	public void Am() throws InterruptedException {

		home = new Homepage(driver);

		webutil = new WebDriver_utility();

		webutil.explicitWait(driver, home.getProfileDropdwon());

		webutil.mouse_Action(driver, home.getProfileDropdwon());

		Thread.sleep(2000);
		home.getLogout().click();

	}

	@AfterClass
	public void Ac() throws InterruptedException {

		Thread.sleep(000);
		driver.quit();

	}

	@AfterTest
	public void At() {

		Reporter.log("Reports closed", true);
		report.flush();

	}

	@AfterSuite
	public void As() {

		Reporter.log("Database disconnected", true);

	}

}
