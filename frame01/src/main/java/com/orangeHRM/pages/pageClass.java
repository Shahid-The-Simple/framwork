package com.orangeHRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.framework.ActionDriver.ActionDriver;

public class pageClass {
	private ActionDriver actiondriver;
	
	private By username = By.name("username");
	private By password = By.name("password");
	private By loginBtn = By.xpath("//*[@id=\"app\"]//button");
	private By errorMsg = By.xpath("//p[text()='Invalid credentials']");


public pageClass(WebDriver driver) {
	this.actiondriver = new ActionDriver(driver);
}
public void login(String user, String pass) {
	actiondriver.entertext(username, "admin");
	actiondriver.entertext(password, "admin123");
	actiondriver.click(loginBtn);
}
public boolean verifyErrorMessage() {
	String expectedMsg = "Invalid credentials";
	String actualMsg = actiondriver.getText(errorMsg);
	actiondriver.compareText(actualMsg, expectedMsg);
	return actualMsg.equals(expectedMsg);
}}

