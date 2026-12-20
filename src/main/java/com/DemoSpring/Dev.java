package com.DemoSpring;

public class Dev {

	
	private Laptop laptop;
	
	public Laptop getLaptop() {
		return laptop;
	}
	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}
	private int age;
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
//	Dev(int age){
//		this.age=age;
//	}
	
	Dev(Laptop laptop){
		this.laptop=laptop;
	}
	Dev(){
		System.out.println("Dev constructor");
	}
	public void build() {
		System.out.println("working on awesome project");
		laptop.build();
	}
}
