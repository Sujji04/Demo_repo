package com.wipro.collections.list;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<String>browser=new Stack<>();
		browser.add("google");
		browser.add("netflix");
		browser.add("hotstar");
		
		
		System.out.println("all the elements:"+browser);
		System.out.println("Top element:"+browser.peek());
		
		System.out.println("remove the elements:"+browser.pop());
		System.out.println("remove the elements:"+browser.pop());

		
		System.out.println("all the elements:"+browser);
		System.out.println("top element:"+browser.peek());
		
	}

}
