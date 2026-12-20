package com.DemoSpring;

public class Dev {

	
	private Laptop laptop;
	
	private int age;
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
	Dev(int age){
		this.age=age;
	}
	Dev(){
		System.out.println("Dev constructor");
	}
	public void build() {
		System.out.println("working on awesome project");
	}
}
