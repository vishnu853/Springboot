package com.dada.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dada.model.Product;
import com.dada.service.ProductService;

@Controller
@RequestMapping("/product")
public class ProductController
{
	@Autowired
	ProductService productService;
	
	@RequestMapping("/")
	public String home()
	{
		return "index.jsp";
	}
	
	@RequestMapping("/addProd")
	public String addProduct(Product product)
	{
		return productService.addProduct(product);
	}
}
