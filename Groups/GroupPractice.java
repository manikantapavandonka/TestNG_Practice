package com.TestNG.Groups;

import org.testng.annotations.Test;

public class GroupPractice {
	
	@Test(groups = "smoke")
	public void loginTest() {
		System.out.println("Login Test");
	}
	
	@Test(groups = "regression")
	public void registrationTest() {
		System.out.println("Registration Test");
	}
	
	@Test(groups = "smoke")
	public void paymentTest() {
		System.out.println("Payment Test");
	}
	
	@Test(groups = "sanity")
	public void searchTest() {
		System.out.println("Search Test");
	}

}
