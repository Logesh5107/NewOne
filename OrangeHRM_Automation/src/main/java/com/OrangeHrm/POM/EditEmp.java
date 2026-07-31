package com.OrangeHrm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EditEmp {

	public EditEmp(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h6[normalize-space()='Employee Information']")
	private WebElement empInfoDrop;

	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement empId;

	@FindBy(xpath = "//button[normalize-space()='Search']")
	private WebElement search;

	@FindBy(xpath = "//span[contains(text(),'Record')]")
	private WebElement recordFound;

	@FindBy(xpath = "//i[contains(@class,'bi-pencil')]/parent::button")
	private WebElement editBtn;

	@FindBy(name = "firstName")
	private WebElement firstName;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	private WebElement saveBtn;

	public WebElement getEmpinfodrop() {
		return empInfoDrop;
	}

	public WebElement getEmpid() {
		return empId;
	}

	public WebElement getSearch() {
		return search;
	}

	public WebElement getEditbtn() {
		return editBtn;
	}

	public WebElement getRecordfound() {
		return recordFound;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getSavebtn() {
		return saveBtn;
	}

}
