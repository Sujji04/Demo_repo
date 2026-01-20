package com.wipro.collections.map;

import java.util.HashMap;
import java.util.Map;

public class Client {

	public static void main(String[] args) {
		ProductService productService=new ProductService();
		Map<Integer, Product> product=new HashMap<>();
		product.put(1, new Product(1, "laptop",(int) 45000.78, 10));
		product.put(2, new Product(2,"mouse",350,10));
		
		productService.addProduct(product,new Product(3,"keyboard",560,12));
		productService.byProduct(product, 1, 8);
		productService.displayProduct(product);
		productService.addStock(product,1,50);
		productService.addStock(product, 3, 20);
		productService.displayProduct(product);

	}

}
