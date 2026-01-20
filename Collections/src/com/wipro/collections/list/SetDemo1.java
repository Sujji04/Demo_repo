package com.wipro.collections.list;

import java.util.HashSet;

public class SetDemo1 {

	public static void main(String[] args) {
		HashSet<Integer> names=new HashSet<>();
		names.add("sachin".hashCode());
		names.add("sachin".hashCode());
		
		System.out.println("elements are:"+names);
		System.out.println("size:"+names.size());
		

	}

}
