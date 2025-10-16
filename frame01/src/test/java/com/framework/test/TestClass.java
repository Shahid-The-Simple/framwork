package com.framework.test;

import java.time.Duration;

import org.testng.annotations.Test;

import com.framework.Base.BaseClass;
import com.ornagehrm.ornagehrmBase;

public class TestClass extends ornagehrmBase {
	
	@Test
	public void sampleTest() {
		String title = driver.getTitle();
		System.out.println("Page title is: " + title);
		assert title.equals("OrangeHRM") : "Title does not match!";
		System.out.println("Title matches, test passed.");
	
	}
	

}
