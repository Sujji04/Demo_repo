package com.wipro.collections.list;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public class IterateDemo {

	public static void main(String[] args) {
		ArrayList<Integer>nums=new ArrayList<>();
		nums.add(2);
		nums.add(3);
		nums.add(4);
		nums.add(12);
		System.out.println("elements are:"+nums);
		Iterator<Integer> itr=nums.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("----iterating using list iterator-----");
		System.out.println("-----forward direction----");
		ListIterator<Integer>listItr=nums.listIterator();
		
		while (listItr.hasNext()) {
		  System.out.println(listItr.next());
		}
		

	      System.out.println("---backward direction---");
	      while(listItr.hasPrevious())
	      {
	    	  System.out.println(listItr.previous());
	      }
	      
	      
	      
	     System.out.println("------using for each loop---------");
		
		for(Integer num: nums)
		{
			System.out.println(num);
		}
		
		System.out.println("--------------");
		
		
		
		
		
		
	}

}

