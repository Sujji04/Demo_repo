package com.wipro;

public class LaptopTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Laptop laptop = new Laptop();

        laptop.setBrand("Dell");
        laptop.setModel("Inspiron 15");
        laptop.setRam(16);
        laptop.setStorage(512);
        laptop.setPrice(75000);

        System.out.println("Laptop Details:");
        System.out.println("Brand: " + laptop.getBrand());
        System.out.println("Model: " + laptop.getModel());
        System.out.println("RAM: " + laptop.getRam() + " GB");
        System.out.println("Storage: " + laptop.getStorage() + " GB");
        System.out.println("Price: ₹" + laptop.getPrice());

	}

}
