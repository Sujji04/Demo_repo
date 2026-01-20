package com.wipro.collections.list;
import java.util.ArrayList;
import Collections;

public class Task {

	public static void main(String[] args) {
		ArrayList<String> javabatch=new ArrayList<>();
		javabatch.add("anil");
		javabatch.add("suraj");
		javabatch.add("rohan");
		javabatch.add("ankit");
		javabatch.add("rohit");
		ArrayList<String> sqlbatch=new ArrayList<>();
		sqlbatch.add("rohit");
		sqlbatch.add("suraj");
		sqlbatch.add("kunal");
		sqlbatch.add("ankit");
		sqlbatch.add("mahesh");
		
		sqlbatch.removeAll(javabatch);
		System.out.println("sql batch:"+sqlbatch);
		
		
		javabatch.addAll(sqlbatch);
		Collections.sort(javabatch);
		System.out.println("final list java batch:"+javabatch);

	}

}
