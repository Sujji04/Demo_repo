package com.wipro.collections.list;


public class HashCodeDemo {

	public static void main(String[] args) {
		String name1="anil";
		String name2="anil";
		
		System.out.println(name1.hashCode());
		System.out.println(name2.hashCode());
		
		System.out.println("-------employee object-----");
		Employee e1=new Employee(1,"mahesh");
		Employee e2=new Employee(1,"mahesh");
		
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());

	}

}
