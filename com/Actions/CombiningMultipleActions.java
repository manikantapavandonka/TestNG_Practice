package com.Actions;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.Keys;

public class CombiningMultipleActions {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///D:/JAVA%20FULL%20STACK%20(10K%20CODERS)/"
				+ "JAVA/SeleniumAutomationFramework/"
				+ "src/test/java/com/Actions/MouseHover.html");
		
		WebElement keyInput = driver.findElement(By.id("keyboardInput"));
		
		Actions act = new Actions(driver);
		
		keyInput.click();
		
		keyInput.sendKeys("Selenium");
		
		act.keyDown(Keys.CONTROL);
		
		act.sendKeys("a");
				
		act.keyUp(Keys.CONTROL);
		
		act.sendKeys("Automation Testing");
		
		act.build().perform();
		
		System.out.println("Result Text: "+keyInput.getAttribute("value"));
		
		driver.quit();
	}

}
