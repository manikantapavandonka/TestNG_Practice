package com.TestNG.Priority;

import org.testng.annotations.Test;

public class PriorityPractice {
	
	@Test(priority = 3)
	public void login() {
		System.out.println("Login Test");
	}
	
	@Test(priority = 1)
	public void addToCart() {
		System.out.println("Add To Cart Test");
	}
	
	@Test(priority = 2)
	public void payment() {
		System.out.println("Payment Test");
	}

}
