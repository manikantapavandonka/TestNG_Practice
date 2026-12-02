package com.Actions;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///D:/JAVA%20FULL%20STACK%20(10K%20CODERS)/"
				+ "JAVA/SeleniumAutomationFramework/"
				+ "src/test/java/com/Actions/MouseHover.html");
		
		WebElement source = driver.findElement(By.id("source"));
		
		WebElement target = driver.findElement(By.id("target"));
		
		Actions act = new Actions(driver);
		
		act.dragAndDrop(source, target).perform();
		
		WebElement result = driver.findElement(By.id("dropResult"));
		
		System.out.println(result.getText());
		
		driver.quit();

	}

}
