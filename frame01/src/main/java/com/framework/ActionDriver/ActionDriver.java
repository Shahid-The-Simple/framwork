package com.framework.ActionDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	
	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(30));
	}
	
	//method to click on element
	public void click(By by) {
		try {
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
		} catch (Exception e) {
			System.out.println("Unable to click on element: " + e.getMessage());
		}
	}
	
	//method to type text in input field
	public void entertext(By by, String text) {
		try {
			waitForElementToBeVisible(by);
			/*
			 * driver.findElement(by).clear(); driver.findElement(by).sendKeys(text);
			 */
			WebElement element = driver.findElement(by);
			element.sendKeys(text);
			element.clear();
		} catch (Exception e) {
			System.out.println("Unable to type in element: " + e.getMessage());
		}
	}
	
	//method to get text from element
	public String getText(By by) {
		String text = "";
		try {
			waitForElementToBeVisible(by);
			text = driver.findElement(by).getText();
		} catch (Exception e) {
			System.out.println("Unable to get text from element: " + e.getMessage());
		}
		return text;
	}
	
	//compare text
	public void compareText(String actual, String expected) {
		if(actual.equals(expected)) {
			System.out.println("Text matches: " + actual);
		} else {
			System.out.println("Text does not match. Actual: " + actual + ", Expected: " + expected);
		}
	}
	
	//scroll to element
	public void scrollToElement(By by) {
		Javascript js = (Javascript) driver;
		try {
			waitForElementToBeVisible(by);
			((JavascriptExecutor) js).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(by));
		} catch (Exception e) {
			System.out.println("Unable to scroll to element: " + e.getMessage());
		}
		
		
	}
	
	//wait for page load
	public void waitForPageLoad() {
		try {
			wait.until(webDriver -> ((String)((org.openqa.selenium.JavascriptExecutor)webDriver).executeScript("return document.readyState")).equals("complete"));
		} catch (Exception e) {
			System.out.println("Page did not load completely: " + e.getMessage());
		}
	}
	
	//method to check if element is displayed
	public boolean isElementDisplayed(By by) {
		boolean isDisplayed = false;
		try {
			waitForElementToBeVisible(by);
			isDisplayed = driver.findElement(by).isDisplayed();
		} catch (Exception e) {
			System.out.println("Element not displayed: " + e.getMessage());
		}
		return isDisplayed;
	}
	
	public void waitForElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			System.out.println("Element not clickable: " +e.getMessage());
		}
	}
	
	//wait for element to be visible
	public void waitForElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			System.out.println("Element not visible: " +e.getMessage());
		}
	}
}
