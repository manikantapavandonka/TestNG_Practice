package com.TestNG.Practice;

import org.testng.annotations.Test;

public class MultipleTest {
	
	@Test
	public void loginTest() {
	    System.out.println("Login Test");
	}

	@Test
	public void registrationTest() {
	    System.out.println("Registration Test");
	}

	@Test
	public void logoutTest() {
	    System.out.println("Logout Test");
	}

}