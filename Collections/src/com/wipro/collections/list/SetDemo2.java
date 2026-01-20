package com.wipro.collections.list;
import java.util.HashSet;
public class SetDemo2 {

	public static void main(String[] args) {
		HashSet<Employee>employees=new HashSet<>();
		employees.add(new Employee(1,"anil"));
		employees.add(new Employee(2,"sachin"));
		employees.add(new Employee(1,"anil"));
		
		for(Employee employee:employees) {
			System.out.println(employee);
		}
		
	}

}
