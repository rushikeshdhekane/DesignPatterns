package com.rushi.builderpattern;

public class Main {

	public static void main(String[] args) {
		
		User user = new User.UserBuilder()
			.setEmailId("r@gmail.com")
			.setUserId("User123")
			.setUserName("Rushi")
			.build();
		
		System.out.println(user);
	}
}
