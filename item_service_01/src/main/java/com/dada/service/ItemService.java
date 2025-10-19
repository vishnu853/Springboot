package com.dada.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.dada.model.Item;
import com.dada.repo.ItemRepository;

@Service
public class ItemService 
{
	@Autowired
	ItemRepository itemRepository;
	
	public Item fetchItem( String itemName)
	{
		return itemRepository.findByItemName(itemName);
	}
	
	public Item getItem( String itemName)
	{
		return itemRepository.getByItemName(itemName);
	}
	
	public Item viewItemName( String itemName)
	{
		return itemRepository.viewItem(itemName);
	}
	
	public Item viewItemPrice(int itemPrice)
	{
		return itemRepository.viewPriceItem(itemPrice);
	}
}

