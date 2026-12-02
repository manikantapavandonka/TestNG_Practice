package com.Actions;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.Keys;

import org.openqa.selenium.interactions.Actions;

public class CopyAndPaste {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///D:/JAVA%20FULL%20STACK%20(10K%20CODERS)/"
				+ "JAVA/SeleniumAutomationFramework/"
				+ "src/test/java/com/Actions/MouseHover.html");
		
		WebElement copy = driver.findElement(By.id("copyInput"));
		
		WebElement paste = driver.findElement(By.id("pasteInput"));
		
		Actions act = new Actions(driver);
		
		act.click(copy);
		
		act.keyDown(Keys.CONTROL);
		
		act.sendKeys("a");
		
		act.sendKeys("c");
		
		act.keyUp(Keys.CONTROL);
		
		act.perform();
		
		act.click(paste).perform();
		
		act.keyDown(Keys.CONTROL);
		
		act.sendKeys("v");
		
		act.keyUp(Keys.CONTROL);
		
		act.perform();
		
		System.out.println(paste.getAttribute("value"));
		
		driver.quit();

	}

}
