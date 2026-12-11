package com.TestNG.DataProvider;

import org.testng.annotations.Test;

import org.testng.annotations.DataProvider;

public class ParallelDataProvider {

	@DataProvider(name = "studentData",
			      parallel = true)
	
	public Object[][] getDate(){
		return new Object[][] {
			{"Ravi", 85, true},
			{"Kiran",90,false},
			{"Arjun",75,true}
		};
	}
	
	@Test(dataProvider = "studentData")
	public void marks(String name, int marks, boolean value) {
		System.out.println("Student Name: "+name);
		System.out.println("Marks: "+marks);
		System.out.println("Result: "+value);
		if(value) {
		    System.out.println("Student Passed");
		}
		else {
		    System.out.println("Student Failed");
		}
		System.out.println("-----------------------------");
	}
}
