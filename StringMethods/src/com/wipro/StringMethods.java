package com.wipro;

public class StringMethods {

	public static void main(String[] args) {
		String s1=new String("hello");
		String s2=new String("world");
		System.out.println("compare values"+s1.equals(s2));
		System.out.println("string length"+s1.length());
		System.out.println("compare hashcode"+(s1==s2));
		System.out.println("compare ignore case"+s1.equalsIgnoreCase(s2));
		System.out.println(s1.charAt(0));
		System.out.println(s1.indexOf('e'));
	}

}
