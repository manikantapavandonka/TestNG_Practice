package com.Actions;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.Keys;

public class KeyBoardActions {

	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///D:/JAVA%20FULL%20STACK%20(10K%20CODERS)/"
				+ "JAVA/SeleniumAutomationFramework/"
				+ "src/test/java/com/Actions/MouseHover.html");
		
		WebElement input = driver.findElement(By.id("keyboardInput"));
		
		Actions act = new Actions(driver);
		
		Thread.sleep(2000);
		act.click(input);
		
		Thread.sleep(2000);
		act.sendKeys("Lucky");
		
		Thread.sleep(2000);
		act.keyDown(Keys.CONTROL);
		
		Thread.sleep(2000);
		act.sendKeys("a");
		
		Thread.sleep(2000);
		act.keyUp(Keys.CONTROL);
		
		Thread.sleep(2000);
		act.perform();
		
		driver.quit();

	}

}
