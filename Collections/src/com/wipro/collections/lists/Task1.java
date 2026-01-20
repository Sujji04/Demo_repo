package com.wipro.collections.lists;

import java.util.HashSet;

public class Task1 {

	public static void main(String[] args) {
		int marks[]= {50,67,45,90,45,67};
		 HashSet<Integer> hs=new HashSet<>();
		 for(Integer mark: marks) {
			 if(!hs.add(mark)) {
				 System.out.println("duplicate element:"+mark);
				 
			 }
		 }
		 System.out.println("unique elements:"+hs);

	}

}
