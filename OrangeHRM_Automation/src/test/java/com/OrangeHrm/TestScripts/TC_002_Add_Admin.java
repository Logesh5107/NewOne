package com.OrangeHrm.TestScripts;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.OrangeHrm.GenericUtilities.Base_Test;
import com.OrangeHrm.GenericUtilities.WebDriver_utility;
import com.OrangeHrm.POM.AdminPage;

public class TC_002_Add_Admin extends Base_Test {

	@Test
	public void User_Is_Able_To_Add_Admin() throws InterruptedException, AWTException {

		admin = new AdminPage(driver);

		admin.getAdminbtn().click();

		admin.getAddbtn().click();

		admin.getUserrole().click();

		webutil = new WebDriver_utility();

		webutil.robot();

		admin.getStatus().click();

		webutil.robot();

		admin.getEmpname().sendKeys("LogeshKumar");

		admin.getUsername().sendKeys("logesh123");

		admin.getPass().sendKeys("Logesh123");

		admin.getConfirmpass().sendKeys("Logesh123");

		admin.getSavebutton();
		
		webutil.explicitWait(driver, admin.getSavebutton());
		
		Thread.sleep(5000);

	}

}
