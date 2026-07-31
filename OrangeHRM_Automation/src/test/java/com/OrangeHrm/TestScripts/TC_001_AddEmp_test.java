package com.OrangeHrm.TestScripts;

import java.awt.AWTException;
import java.io.FileNotFoundException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.OrangeHrm.GenericUtilities.Base_Test;
import com.OrangeHrm.GenericUtilities.WebDriver_utility;
import com.OrangeHrm.POM.AddEmployee;

public class TC_001_AddEmp_test extends Base_Test {

	@Test
	public void AddEmployee() throws FileNotFoundException, AWTException, InterruptedException {

		addemp = new AddEmployee(driver);

		addemp.getPim().click();

		webutil = new WebDriver_utility();

		webutil.explicitWait(driver, addemp.getAddEmp());

		addemp.getAddEmp().click();

		webutil.explicitWait(driver, addemp.getFirstname());

		addemp.getFirstname().sendKeys("Logesh");

		addemp.getLastname().sendKeys("kumar");

		webutil.explicitWait(driver, addemp.getSavebtn());

		webutil.javaScriptExecutorclick(driver, addemp.getSavebtn());
		
		Assert.assertEquals("Successfully saved", "");

		Thread.sleep(2000);

	}
}
