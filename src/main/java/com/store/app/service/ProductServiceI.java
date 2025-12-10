package com.store.app.service;

import java.util.List;

import com.store.app.model.Product;

public interface ProductServiceI {

	List<Product> getProducts();

	Product getProductById(int id);

	void saveProduct(Product p);

	void editProduct(int id, Product p);

	List<Product> deleteProduct(int id);

	
	}
