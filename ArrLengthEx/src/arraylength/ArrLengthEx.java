package arraylength;

import java.util.Scanner;

public class ArrLengthEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size: ");
		int size=sc.nextInt();       //takes array size from user
		int arr[]=new int[size];      //creates array dynamically
		System.out.println("Enter elements: ");
		for (int i=0;i<arr.length;i++) {   //loop runs till last index
			arr[i]=sc.nextInt();
		}
		System.out.println("Array elements are: ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		

	}

}
