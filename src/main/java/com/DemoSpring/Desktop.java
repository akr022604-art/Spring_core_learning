package com.DemoSpring;

public class Desktop implements Computer{
   
	
	Desktop(){
		System.out.println("Dektop constructor");
	}
	@Override
	public void build() {
		System.out.println("building in Desktop");
	}
}
