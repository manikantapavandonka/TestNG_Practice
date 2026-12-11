package com.TestNG.DataProvider;

import org.testng.annotations.Test;

import org.testng.annotations.DataProvider;

public class DataProviderPractice {
	
	@DataProvider(name = "studentData")
	
	public Object[][] getDate(){
		
		return new Object[][] {
			{"admin", "admin123"},
			{"user1", "user123"},
			{"test",  "test123"}
		};
	}
	
	@Test(dataProvider = "studentData")
	public void loginTest(String name, String password) {
		
		System.out.println("Username: "+name);
		System.out.println("password: "+password);
	}

}
