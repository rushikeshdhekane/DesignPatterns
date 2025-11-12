package com.rushi.singletone;

public class Samosa {

	private static Samosa samosa;
	
	//constructor
	private Samosa() {
		
	}
	
	//Lazy way to creting single object
	public static Samosa getSamosa() {
		
		//object of this class
		
		if(samosa == null) 
		{
			//synchronized for thred safety
			synchronized (Samosa.class) {
				if(samosa == null) {
					samosa = new Samosa();
				}
			}
		}
		
		return samosa;
	}
}
