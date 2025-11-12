package com.rushi.factory;

public class AndroidDeveloper implements Employee{

	@Override
	public int getSalary() {
		System.out.println("Getting Android Developer Salary");
		return 70000;
	}

}
