package com.TestNG.BeforeAfterPractice;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.AfterMethod;

public class FirstBeforeAfterTest {
	
	@BeforeMethod
	public void loginPage() {
		System.out.println("Login Page Opened");
	}
	
	@Test
	public void searchProduct() {
		System.out.println("Products Page Opened");
	}
	
	@Test
	public void addToCart() {
		System.out.println("Items Added To Cart");
	}
	
	@Test
	public void placeOrder() {
		System.out.println("Order Placed Successfully");
	}
	
	@AfterMethod
	public void exit() {
		System.out.println("Page Closed");
		System.out.println();
	}

}
