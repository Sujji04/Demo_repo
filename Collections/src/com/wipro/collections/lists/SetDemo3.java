package com.wipro.collections.lists;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetDemo3 {

	public static void main(String[] args) {
		HashSet<Integer> hs=new HashSet<>();
		hs.add(8);
		hs.add(7);
		hs.add(7);
		hs.add(12);
		hs.add(5);
		System.out.println("hashset:"+hs);
		
		
		LinkedHashSet<Integer> lhs=new LinkedHashSet<>();
		lhs.add(8);
		lhs.add(7);
		lhs.add(7);
		lhs.add(12);
		lhs.add(5);
		System.out.println("linkedhashset:"+lhs);
		
		
		TreeSet<Integer> ts = new TreeSet<>();
		ts.add(8);
		ts.add(7);
		ts.add(7);
		ts.add(12);
		ts.add(5);
		
		System.out.println("TreeSet :"+ ts);
		
		TreeSet<Integer> employees=new TreeSet<>();
		employees.addAll(new Employee());
		HashSet<Integer> empoyees;
		empoyees.addAll(new Employee());
		System.out.println("TreeSet emp object: "+employees);
	}

}
