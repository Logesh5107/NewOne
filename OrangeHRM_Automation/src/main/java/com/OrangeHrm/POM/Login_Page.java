package com.OrangeHrm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {

	public Login_Page(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "username")
	private WebElement user;

	@FindBy(name = "password")
	private WebElement pass;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login;

	public WebElement getUser() {
		return user;
	}

	public WebElement getPass() {
		return pass;
	}

	public WebElement getLogin() {
		return login;
	}

}
