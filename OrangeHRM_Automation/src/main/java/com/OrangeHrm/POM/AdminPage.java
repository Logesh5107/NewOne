package com.OrangeHrm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {

	public AdminPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminbtn;

	@FindBy(xpath = "//button[text()=' Add ']")
	private WebElement addbtn;

	@FindBy(xpath = "(//div[@class='oxd-select-text--after'])[1]")
	private WebElement userrole;

	@FindBy(xpath = "(//div[@class='oxd-select-text--after'])[2]")
	private WebElement status;

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement empname;

	@FindBy(xpath = "(//input[@autocomplete='off' ])[1]")
	private WebElement username;

	@FindBy(xpath = "//label[text()='Password']/../following-sibling::div/input")
	private WebElement pass;

	@FindBy(xpath = "//label[text()='Confirm Password']/../following-sibling::div/input")
	private WebElement confirmpass;

	@FindBy(xpath = "//button[text()=' Save ']")
	private WebElement savebutton;

	public WebElement getAdminbtn() {
		return adminbtn;
	}

	public WebElement getAddbtn() {
		return addbtn;
	}

	public WebElement getUserrole() {
		return userrole;
	}

	public WebElement getStatus() {
		return status;
	}

	public WebElement getEmpname() {
		return empname;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPass() {
		return pass;
	}

	public WebElement getConfirmpass() {
		return confirmpass;
	}

	public WebElement getSavebutton() {
		return savebutton;
	}

}
