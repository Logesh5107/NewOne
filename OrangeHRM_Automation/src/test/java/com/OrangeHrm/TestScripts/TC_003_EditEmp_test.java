package com.OrangeHrm.TestScripts;

import org.testng.annotations.Test;

import com.OrangeHrm.GenericUtilities.Base_Test;
import com.OrangeHrm.GenericUtilities.WebDriver_utility;
import com.OrangeHrm.POM.AddEmployee;
import com.OrangeHrm.POM.EditEmp;

public class TC_003_EditEmp_test extends Base_Test {

	@Test
	public void user_is_able_Edit_Emp_details()

	{
		webutil = new WebDriver_utility();

		addemp = new AddEmployee(driver);

		addemp.getPim().click();

		edit = new EditEmp(driver);

		webutil.javaScriptExecutorclick(driver, edit.getEmpinfodrop());

//		edit.getEmpinfodrop().click();

		webutil.explicitWait(driver, edit.getEmpid());

		edit.getEmpid().sendKeys("0295");

		edit.getSearch().click();

		webutil.javaScriptScrollIntoView(driver, edit.getRecordfound());

		webutil.explicitWait(driver, edit.getEditbtn());

		webutil.javaScriptExecutorclick(driver, edit.getEditbtn());

		edit.getEditbtn().click();

		webutil.explicitWait(driver, edit.getFirstName());

		edit.getFirstName().clear();

		edit.getFirstName().sendKeys("Karthi");

		edit.getSavebtn().click();

	}
}
