package com.OrangeHrm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//span[text()='Dashboard']")
	private WebElement dashboard;


	public WebElement getDashboard() {
		return dashboard;
	}
	
	
	
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement profileDropdwon;
	
	
	
	@FindBy(linkText = "Logout")
	private WebElement logout;


	public WebElement getProfileDropdwon() {
		return profileDropdwon;
	}


	public WebElement getLogout() {
		return logout;
	}
	
	
	
	
	

}
