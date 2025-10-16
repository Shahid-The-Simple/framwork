package com.orangeHRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.framework.ActionDriver.ActionDriver;

public class HomePage {

	private ActionDriver actiondriver;
	
	//define locators using by class
	private By AdminTab = By.xpath("//span[text()='Admin']");
	private By UserIDButton = By.className("oxd-userdropdown-tab");
	private By LogoutButton = By.xpath("//*[text()=\"Logout\"]");
	private By HRMLogo = By.xpath("//div[@class='oxd-brand-logo']//img");
	
	public HomePage(WebDriver driver) {
		this.actiondriver = new ActionDriver(driver);
	
}
	//Admin tab is visible method
	public boolean VisbileAdminTab() {
		return actiondriver.isElementDisplayed(AdminTab);
	}
	//HRM logo is visible method
	public boolean VisibleHRMLogo() {
		return actiondriver.isElementDisplayed(HRMLogo);
	}
	//Logout method
	public void logout() {
		actiondriver.click(UserIDButton);
		actiondriver.click(LogoutButton);
	}
	
	
}