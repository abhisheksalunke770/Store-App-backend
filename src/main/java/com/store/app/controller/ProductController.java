package com.store.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.store.app.model.Product;
import com.store.app.service.ProductServiceI;

@CrossOrigin("*")
@RestController
public class ProductController {

	@Autowired
	ProductServiceI psi;
	
	//http://localhost:3000/products
	@GetMapping("/products")
	public List<Product> getProduct(){
		return psi.getProducts();
	}
	@PostMapping("/products")
	public void saveProduct(@RequestBody Product p) {
		psi.saveProduct(p);
	}
	@GetMapping("/products/{id}")
	public Product getProductById(@PathVariable("id") int id) {
		return psi.getProductById(id);
	}
	
	@PutMapping("/updateProduct/{id}")
	public void editProduct(@PathVariable int id,@RequestBody Product p)
	{
	  psi.editProduct(id,p);
	}
	@DeleteMapping("products/{id}")
	public String deleteProduct(@PathVariable int id) {
		psi.deleteProduct(id);
		return "success";
	}
	
	
}
