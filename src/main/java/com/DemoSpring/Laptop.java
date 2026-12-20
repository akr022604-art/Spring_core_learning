package com.DemoSpring;

public class Laptop implements Computer {
	Laptop(){
		System.out.println("Laptop constuctor");
	}
  public void   build() {
	  System.out.println("Building in Laptop");
  }
}
