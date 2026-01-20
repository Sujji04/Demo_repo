package com.wipro.collections.list;
import java.util.*;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsDemo {

	public static void main(String[] args) {
		ArrayList<Integer>num2=new ArrayList<Integer>();
		num2.add(3);
		num2.add(4);
		num2.add(14);
		num2.add(3);
		num2.add(16);
		System.out.println("elements are before sorting:"+num2);
		Collections.sort(num2);
		

	}

}
