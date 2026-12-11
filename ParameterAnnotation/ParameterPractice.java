package com.TestNG.ParameterAnnotation;

import org.testng.annotations.Test;

import org.testng.annotations.Parameters;

public class ParameterPractice {
	
	@Test
	@Parameters({"username","password"})
	public void loginTest(String username,String password) {
		
		System.out.println("Username: "+username);
		
		System.out.println("Password: "+password);
		
	}

}
