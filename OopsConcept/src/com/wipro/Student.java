package com.wipro;

public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sid;
		String sname;
	    public Student() {
			super();
			System.out.println("Student object created..");
		}
		public Student(int sid,String sname) {
			super();
			this.sid=sid;
			this.sname=sname;
			
			System.out.println("Student object created instance variables");
		}
		public static void main(String[] args) {
			Student s1=new Student();
			System.out.println(s1);
			System.out.println(s1.sid);
			 Student s2=new Student();
			 System.out.println(s2);
		}

	}}
