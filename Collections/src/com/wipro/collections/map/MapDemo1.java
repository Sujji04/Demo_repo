package com.wipro.collections.map;

import java.util.HashMap;

public class MapDemo1 {

	public static void main(String[] args) {
		
		//based on key,own order
		HashMap<Integer,String> hm=new HashMap<>();
		hm.put(1, "sachin");
		hm.put(2, "anil");
		hm.put(1,"manas");		
		hm.put(3, "anil");
		System.out.println(hm);
		
		
		HashMap<String,String> hm1=new HashMap<>();
		hm1.put( "sachin","batsman");
		hm1.put( "dhoni","wicket-keeper");
		hm1.put("rahul","batsman");		
		hm1.put("dhoni","captain");
		hm1.putIfAbsent("rahul","coach");
		hm1.putIfAbsent("dinesh","wicket-keeper");
		System.out.println(hm1);

	}

}
