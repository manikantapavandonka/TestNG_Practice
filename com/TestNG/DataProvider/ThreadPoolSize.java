package com.TestNG.DataProvider;

import org.testng.annotations.Test;

import org.testng.annotations.DataProvider;

public class ThreadPoolSize {

	@DataProvider(
			      name = "studentData",
			      parallel = true
			      )
	public Object[][] getDate(){
		return new Object[][]{
			 {"Ravi", 85, true},
		     {"Kiran", 90, false},
		     {"Arjun", 75, true},
		     {"Manoj", 80, true},
		     {"Ram", 60, false}
		};
	}
	
	@Test(dataProvider = "studentData")
	public void studentDetails(String name,int marks, boolean result) {
		
		System.out.println("Student Name: "+name);
		System.out.println("Marks: "+marks);
		System.out.println("Result: "+result);
		if(result == true) {
			System.out.println("Student Passed");
		}else {
			System.out.println("Student Failed");
		}
		System.out.println("--------------------------");
	}
}
