package com.rushi.factory;

public class DeveloperClient {

	public static void main(String[] args) {
		//factory class responsibility to creating object for interface implemented class
		Employee employee = EmployeeFactory.getEmployee("ANDROID DEVELOPER");
		System.out.println(employee.getSalary());
		
		Employee employee1 = EmployeeFactory.getEmployee("WEB DEVELOPER");
		System.out.println(employee1.getSalary());
	}
	
}
