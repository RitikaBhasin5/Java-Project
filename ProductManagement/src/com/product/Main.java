package com.product;

import java.util.List;

import com.product.entity.Product;
import com.product.service.ProductService;

public class Main {
	public static void main(String[] args) {
		ProductService service = new ProductService();
/*	service.addProduct(new Product("Asus vivoBook", "Laptop", "Brown Table", 2025));
		service.addProduct(new Product("Lenovo", "Computer", "Black Table", 2022));
		service.addProduct(new Product("Apple", "Mac Book", "Black Table", 2023));
		service.addProduct(new Product("Dell", "Laptop", "White Table", 2024));
*/
		List<Product> products = service.getAllProducts();
		for(Product prd : products) {
			System.out.println(prd);
		}
	
	    System.out.println("===================================================");
		
		List<Product> prd = service.getProduct("Asus vivoBook");
		System.out.println(prd);
		
		System.out.println("===================================================");
		
	List<Product> prods = service.getProductWithText("black");
		for(Product prd1 : prods) {
			System.out.println(prd1);
		}
		
		System.out.println("===================================================");
		
/*		List<Product> product = service.getProductWithPlace("White Table");
		for(Product prd2 : product) {
			System.out.println(prd2);
		}
		
		System.out.println("===================================================");
		
		List<Product> wrntProd = service.getProductInWarranty(2024);
		for(Product prd3 : wrntProd) {
			System.out.println(prd3);
		} */
		
	}
}
