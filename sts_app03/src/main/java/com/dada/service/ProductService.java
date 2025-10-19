package com.dada.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dada.model.Product;
import com.dada.repository.ProductRepository;

@Service
public class ProductService 
{
	@Autowired
	ProductRepository productRepository;
	
	public String addProduct(Product product)
	{
		productRepository.save(product);
		
		return "index.jsp";
	}
}
 