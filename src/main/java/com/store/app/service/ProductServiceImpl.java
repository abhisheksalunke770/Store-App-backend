package com.store.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.app.model.Product;
import com.store.app.repository.ProductRepository;



@Service
public class ProductServiceImpl implements ProductServiceI {

	@Autowired
	ProductRepository pr;

	@Override
	public List<Product> getProducts() {
		
		return pr.findAll();
	}

	@Override
	public void saveProduct(Product p) {
		
		pr.save(p);
	}
	@Override
	public Product getProductById(int id) {
		
		return pr.findById(id).get();
	}

	@Override
	public void editProduct(int id, Product p) {
		Product p1 = pr.findById(id).get();
		p1.setProductName(p.getProductName());
		p1.setPrice(p.getPrice());
		p1.setCategory(p.getCategory());
		p1.setDescription(p.getDescription());
		p1.setInStock(p.getInStock());
		p1.setSupplier(p.getSupplier());
		pr.save(p1);
		
		
	}

	@Override
	public List<Product> deleteProduct(int id) {
		pr.deleteById(id);
		return pr.findAll();
	}

	

	

	
	
	
}
