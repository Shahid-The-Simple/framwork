package com.framework.test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.framework.ActionDriver.ActionDriver;
import com.framework.Base.BaseClass;
import com.orangeHRM.pages.HomePage;
import com.orangeHRM.pages.pageClass;

public class pageClassTest extends BaseClass {

	private HomePage home;
	private pageClass login;
	//To Do
	@BeforeMethod
public void setupPages() {
		login = new pageClass(driver);
		home = new HomePage(driver);
	}
	@Test
public void validateLogin() throws InterruptedException {
		login.login("admin", "admin123");
		boolean isAdminTabVisible = home.VisbileAdminTab();
		assert isAdminTabVisible : "Admin tab is not visible, login might have failed.";
		System.out.println("Login successful, Admin tab is visible.");
		home.logout();
		//Test
		
		//wait(2000);
	}}
	