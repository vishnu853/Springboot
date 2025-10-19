package com.dada.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.dada.model.Item;
import com.dada.service.ItemService;

@RestController
@RequestMapping("/item")
public class ItemController 
{
	@Autowired
	ItemService itemService;
	
	@GetMapping("/fetch/{itemName}")
	public Item fetchItem(@PathVariable String itemName)
	{
		return itemService.fetchItem(itemName);
	}
	
	@GetMapping("/get/{itemName}")
	public Item getItem(@PathVariable String itemName)
	{
		return itemService.getItem(itemName);
	}
	
	@GetMapping("/view/{itemName}")
	public Item viewItem(@PathVariable String itemName)
	{
		return itemService.viewItemName(itemName);
	}
	
	@GetMapping("/see/{itemPrice}")
	public Item viewItem(@PathVariable int itemPrice)
	{
		return itemService.viewItemPrice(itemPrice);
	}
	
	
}
