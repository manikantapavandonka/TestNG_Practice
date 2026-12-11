package com.TestNG.BeforeAfterPractice;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeGroups;

import org.testng.annotations.AfterGroups;

public class BeforeAndAfterGroups {
	
	@BeforeGroups("smoke")
	public void start() {
		System.out.println("Smoke Group started");
	}
	
	@Test(groups = "smoke")
	public void login() {
		System.out.println("Login Test");
	}
	
	@Test(groups = "smoke")
	public void logout() {
		System.out.println("Logout Test");
	}
	
	@AfterGroups("smoke")
	public void end() {
		System.out.println("Smoke Group Completed");
	}

}
