package com.wipro.collections.list;
import java.util.ArrayList;
public class ArrayListDemo2 {

	public static void main(String[] args) {
		ArrayList<String>names=new ArrayList<String>();
		System.out.println("size of array list,before adding :"+names.size());
        names.add("srujana");
		names.add("sujji");
		
		names.add("sruji");
		
		names.add("suji");
		
		names.add("sujana");
		System.out.println("size of array list,before adding :"+names);
		System.out.println("display all the names:"+names);
		names.remove(1);
		names.remove("meghana");
		System.out.println("after remove :"+names);
		names.set(1,"sujji");
		System.out.println("after update,"+names);
		System.out.println("search: "+names.contains("srujana"));
		System.out.println("get the element by index :"+names.get(1));
		names.clear();
		System.out.println("after clear names :"+names);
		
	}

}
