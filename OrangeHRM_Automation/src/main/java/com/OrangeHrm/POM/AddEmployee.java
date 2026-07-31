package com.OrangeHrm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployee {

	public AddEmployee(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pim;

	@FindBy(xpath = "//button[text()=' Add ']")
	private WebElement addEmp;

	@FindBy(name = "firstName")
	private WebElement firstname;

	@FindBy(name = "lastName")

	private WebElement lastname;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement savebtn;

	public WebElement getPim() {
		return pim;
	}

	public WebElement getAddEmp() {
		return addEmp;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

}
