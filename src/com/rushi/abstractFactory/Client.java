package com.rushi.abstractFactory;

public class Client {

	public static void main(String[] args) {
		
		//factory of factories 
		// I want to get android developer
		
		Employee e1 =EmployeeFactory.getEmployee(new AndroidDevFactory());
		e1.name();
		e1.salary();
	}
}
