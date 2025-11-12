package com.rushi.factory;

public class WebDeveloper implements Employee{

	@Override
	public int getSalary() {
		System.out.println("Getting web Developer Salary");
		return 50000;
	}

}
