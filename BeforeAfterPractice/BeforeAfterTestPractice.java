package com.TestNG.BeforeAfterPractice;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeTest;

import org.testng.annotations.AfterTest;

public class BeforeAfterTestPractice {
	
	@BeforeTest
	public void start() {
		System.out.println("Test Execution Started");
	}
	
	@Test
	public void login() {
		System.out.println("Login Test Executed");
	}
	
	@Test
	public void register() {
		System.out.println("Register Test Executed");
	}
	
	@AfterTest
	public void end() {
		System.out.println("Test Execution Completed");
	}

}
