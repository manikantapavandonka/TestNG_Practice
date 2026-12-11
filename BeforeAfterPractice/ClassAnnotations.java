package com.TestNG.BeforeAfterPractice;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeClass;

import org.testng.annotations.AfterClass;

public class ClassAnnotations {
	
	@BeforeClass
	public void start() {
		System.out.println("Class Started");
	}
	
	@Test
	public void login() {
		System.out.println("Login Test Executed");
	}
	
	@Test
	public void register() {
		System.out.println("Register Test Executed");
	}
	
	@Test
	public void logout() {
		System.out.println("Logout Test Executed");
	}
	
	@AfterClass
	public void end() {
		System.out.println("Class Completed");
	}

}
