package com.wipro.collections.map;

import java.util.HashMap;
import java.util.Map;

public class MapDemo2 {

	public static void main(String[] args) {
		HashMap<Integer,String> hm=new HashMap<>();
		hm.put(1, "sachin");
		hm.put(2, "anil");
		hm.put(6,"manas");		
		hm.put(3, "anil");
		
		//methods
		System.out.println(hm);
		System.out.println("get the object,based on key:"+hm.get(6));
		System.out.println("key all keys:"+hm.keySet());
		System.out.println("Set all values:"+hm.values());
		System.out.println("Get key and value:"+hm.entrySet());
		System.out.println("contains key:"+hm.containsKey(7));
		
		System.out.println("-------iterating------");
		for(Integer key: hm.keySet()) {
			System.out.println(hm.get(key));
		}
		System.out.println("-----iterating using entry set----");
		for(Map.Entry<Integer,String> h: hm.entrySet()) {
			System.out.println(h);
		}
	}

}
