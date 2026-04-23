package com.garbagecollection;

public class Demo {
	protected void finalize() {
		System.out.println("object is garbage collected");
	}
}
