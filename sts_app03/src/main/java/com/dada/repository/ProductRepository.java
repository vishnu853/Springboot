package com.dada.repository;

import org.springframework.data.repository.CrudRepository;

import com.dada.model.Product;

public interface ProductRepository extends CrudRepository<Product,Integer>  
{
	
}
