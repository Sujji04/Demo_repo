package com.wipro.collections.map;
import java.util.Map;

public class ProductService {
	void addProduct(Map<Integer,Product>product,Product newProduct) {
		product.put(newProduct.getId(), newProduct);
		System.out.println("product successfully added ");
	}
	
	void displayProduct(Map<Integer,Product>product) {
		for(Product p:product.values()) {
			System.out.println(p);
		}
	}
	
	
	void byProduct(Map<Integer,Product> product,int productid,int quantity) {
		
		//check weather the product is exists or not
		if(!product.containsKey(productid)) {
			System.out.println("product not found");
			return;
		}
		if(quantity<=0) {
			System.out.println("invalid quantity");
			return;
		}
		
		//select the product which you are buying
		Product product2=product.get(productid);
		
		//check the stock,against the product you are buying
		if(quantity>product2.getQuantity()) {
			System.out.println("not enough stock");
		}
		
		product2.setQuantity(product2.getQuantity()-quantity);
		
		System.out.println("you have successfully bought");
		System.out.println("Name:"+product2.getName() +" "+quantity);
	}
	void addStock(Map<Integer,Product>product,int productid,int quantity) {
		Product product2=product.get(productid);
		product2.setQuantity(product2.getQuantity()+ quantity);
		System.out.println("successfully update the quantity");
		
		
	}

}
