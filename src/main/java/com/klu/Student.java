package com.klu;

import org.springframework.beans.factory.annotation.Autowired;

public class Student 
{
	@Autowired 
	Course c1;
	public void display() {
		System.out.println("Course Name is:"c1.getCourseName());
	}
	

}
