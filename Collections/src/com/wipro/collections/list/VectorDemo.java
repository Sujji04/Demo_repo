package com.wipro.collections.list;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		Vector<String>names=new Vector<>();
		System.out.println("size of vector,before adding:"+names.size());
		names.add("anil");
		names.add("sourab");
		names.add("mahesh");
		names.add("manas");
		names.add("manoj");
		System.out.println("size after adding:"+names.size());
		System.out.println("elements are :"+names);
		System.out.println("first element:"+names.firstElement());
		System.out.println("last element:"+names.lastElement());
		
	}

}
