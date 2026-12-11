package com.TestNG.SuiteAnnotations;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeSuite;

import org.testng.annotations.AfterSuite;

public class SuiteAnnotations {
	
	@BeforeSuite
	public void start() {
		System.out.println("Automation Suite Started");
	}
	
	@Test
	public void login() {
		System.out.println("Login Test Executed");
	}
	
	@Test
	public void register() {
		System.out.println("Register Test Executed");
	}
	
	@AfterSuite
	public void exit() {
		System.out.println("Automation Suite Completed");
	}

}
