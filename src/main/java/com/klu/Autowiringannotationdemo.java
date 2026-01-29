package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClasssPathXmlApplicationContext;

public class Autowiringannotationdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context =new ClasssPathXmlApplicationContext("beanconfig.xml");
		Student s1=context.getBean(Student.class);

	}

}
