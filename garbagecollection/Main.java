package com.garbagecollection;

public class Main {
	public static void main(String[] args) {
		Demo d1 = new Demo();
		Demo d2 = new Demo();
		
		d1 = null;
		d2 = null;
		
		System.gc();
	}
}
