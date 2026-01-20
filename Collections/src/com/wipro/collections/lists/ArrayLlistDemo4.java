package com.wipro.collections.lists;
import java.util.ArrayList;

public class ArrayLlistDemo4 {

	public static void main(String[] args) {
		ArrayList<Employee> employees=new ArrayList<>();
		employees.add(new Employee(1,"anil","hr",25,78000.90));
		employees.add(new Employee(2,"suraj","developer",26,98000.90));
        employees.add(new Employee(3,"mahesh","hr",35,56000.90));
        employees.add(new Employee(4,"ankit","tester",25,91000.90));
        
        System.out.println(employees);
        System.out.println("------display all the employees------");
        for(Employee employee:employees)
        	System.out.println(employee);
        System.out.println("------display only hr-----");
        for(Employee employee:employees)
        {
        	if(employee.getDept().equalsIgnoreCase("hr"))
                   System.out.println(employee);
        }
        
	}

}
